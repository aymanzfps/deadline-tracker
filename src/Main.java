import java.time.LocalDate;

public class Main {

    void main() {
        Deadline d1 = new Deadline("next_month", LocalDate.of(2026, 12, 2));
        Deadline d2 = new Deadline("overdue", LocalDate.of(2026, 11, 20));
        Deadline d3 = new Deadline("today", LocalDate.of(2026, 11, 28));

        DeadlineList deadlines = new DeadlineList();
        deadlines.add(d1);
        deadlines.add(d2);
        deadlines.add(d3);


        for (Deadline d: deadlines.getDeadlines()) {
            IO.println(d.daysLeft());
        }

        deadlines.sort();

        for (Deadline d: deadlines.getDeadlines()) {
            IO.println(d.daysLeft());
        }

        deadlines.remove(d2);

        IO.println("-----------");
        for (Deadline d: deadlines.getDeadlines()) {
            IO.println(d.daysLeft());
        }

    }
}
