import java.io.*;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;

public class DeadlineList {
    private ArrayList<Deadline> deadlines = new ArrayList<>();
    private static final String DEADLINES_FILE = "data/deadlines.csv" ;

    public void add(Deadline d) {
        deadlines.add(d);
    }

    public void remove(Deadline d) {
        deadlines.remove(d);
    }

    /**
     * Sorts the deadline list in ascending order
     * the list will start from overdue dates all the way to the farthest due dates
     */
    public void sort() {
        deadlines.sort(Comparator.comparing(Deadline::daysLeft));
    }


    public ArrayList<Deadline> getDeadlines() {
        return new ArrayList<>(deadlines); // return the clone to prevent accidental change

    }

    public int size() {
        return deadlines.size();
    }


    /**
     * Saves the deadlines array list into a csv file
     *
     * @return a boolean to indicate if saving has been successful or not
     */
    public boolean save() {
        try (PrintWriter pw = new PrintWriter(new FileOutputStream(DEADLINES_FILE))) {
            for (Deadline d : deadlines) {
                pw.print(d.getName());
                pw.print(",");
                pw.println(d.getDue());
            }
            return true;
        } catch (FileNotFoundException e) {
            System.out.println("Could not open file: " + e.getMessage()); // not using IO.println() so older Java versions can run
            return false;
        }
    }

    public boolean load() {
        try (BufferedReader br = new BufferedReader(new FileReader(DEADLINES_FILE))) {
            String line;
            while((line = br.readLine()) != null) {
                int lastComma = line.lastIndexOf(",");
                if (lastComma == -1) {  // skips the line if there is no comma in the line
                    continue;
                }
                String name = line.substring(0, lastComma).trim();
                String due = line.substring(lastComma + 1).trim();

                try {
                    Deadline d = new Deadline(name, LocalDate.parse(due));
                    deadlines.add(d);
                } catch (DateTimeException e) {
                    // skips the line if date is not in the correct format
                }
            }
            return true;
        } catch (IOException e) {
            return false;
        }
    }
}
