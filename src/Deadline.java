import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Deadline {
    private String name;
    private LocalDate due;


    public Deadline(String name, LocalDate due) {
        this.name = name;
        this.due = due;
    }


    /**
     * This method calculates the day difference between two dates
     * In our case it is the due date and current date
     *
     *
     * @return the days left until deadline in long; negative number means its overdue;
     * zero means its due today
     *
     */
    public long daysLeft() {
        return ChronoUnit.DAYS.between(LocalDate.now(), due);
    }


    public String getName() {
        return name;
    }

    public LocalDate getDue() {
        return due;
    }
}
