import javax.swing.*;

public class Main {

    void main() {
        DeadlineList deadlineList = new DeadlineList();
        deadlineList.load();
        deadlineList.sort();
        SwingUtilities.invokeLater(() -> {
            new DeadlineWindow(deadlineList);
        });
    }
}
