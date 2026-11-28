import java.time.LocalDate;

public class Main {

    void main() {
        Deadline d1 = new Deadline("next_month", LocalDate.of(2026, 12, 2));
        Deadline d2 = new Deadline("overdue", LocalDate.of(2026, 11, 20));
        Deadline d3 = new Deadline("today", LocalDate.of(2026, 11, 28));

        IO.println(d1.daysLeft());
        IO.println(d2.daysLeft());
        IO.println(d3.daysLeft());

    }
}
