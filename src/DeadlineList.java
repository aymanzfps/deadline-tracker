import java.util.ArrayList;
import java.util.Comparator;

public class DeadlineList {
    private ArrayList<Deadline> deadlines = new ArrayList<>();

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
}
