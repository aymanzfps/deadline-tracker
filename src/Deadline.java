import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Deadline {
    private String name;
    private LocalDate due;


    public Deadline(String name, LocalDate due) {
        this.name = name;
        this.due = due;
    }

    public long daysLeft() {
        return ChronoUnit.DAYS.between(LocalDate.now(), due);
    }
}
