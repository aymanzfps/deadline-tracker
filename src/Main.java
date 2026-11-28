

public class Main {

    void main() {
        DeadlineList deadlineList = new DeadlineList();
        deadlineList.load();

        for (Deadline d : deadlineList.getDeadlines()) {
            IO.print(d.getName() + " ");
            IO.println(d.getDue());

        }
    }
}
