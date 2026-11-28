import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class DeadlineWindow {
    private JFrame frame = new JFrame("Deadline Tracker");
    private DeadlineList deadlineList;
    private DefaultTableModel model;

    public DeadlineWindow(DeadlineList deadlineList) {
        this.deadlineList = deadlineList;
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        String[] columns = {"Tasks", "Due Date", "Days Left"};
        model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        frame.add(new JScrollPane(table));

        refresh();
        frame.setVisible(true);
    }

    public void refresh() {
        model.setRowCount(0);
        for (Deadline d : deadlineList.getDeadlines()) {
            model.addRow(new Object[]{ d.getName(), d.getDue(), d.daysLeft()});
        }
    }

}
