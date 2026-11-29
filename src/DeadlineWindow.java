import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.DateTimeException;
import java.time.LocalDate;

public class DeadlineWindow {
    private JFrame frame = new JFrame("Deadline Tracker");
    private DeadlineList deadlineList;
    private DefaultTableModel model;
    private JTextField nameField;
    private JTextField dateField;

    public DeadlineWindow(DeadlineList deadlineList) {
        this.deadlineList = deadlineList;
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        String[] columns = {"Tasks", "Due Date", "Days Left"};
        model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        frame.add(new JScrollPane(table));

        nameField = new JTextField(10);
        dateField = new JTextField(10);
        JButton addButton = new JButton("Add Deadline");
        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Due (YYYY-MM-DD):"));
        inputPanel.add(dateField);
        inputPanel.add(addButton);
        frame.add(inputPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addDeadline());

        refresh();
        frame.setVisible(true);
    }

    public void refresh() {
        model.setRowCount(0);
        for (Deadline d : deadlineList.getDeadlines()) {
            model.addRow(new Object[]{ d.getName(), d.getDue(), d.daysLeft()});
        }
    }

    public void addDeadline() {
        String name = nameField.getText().trim();
        String dateString = dateField.getText().trim();
        LocalDate date;

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Name cannot be blank", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }


        try {
            date = LocalDate.parse(dateString);
        } catch (DateTimeException e) {
            JOptionPane.showMessageDialog(frame, "Please enter the date as YYYY-MM-DD (e.g. 2026-12-05).", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        deadlineList.add(new Deadline(name, date));
        deadlineList.sort();
        if (!deadlineList.save()) {
            JOptionPane.showMessageDialog(frame, "File could not be saved", "Error", JOptionPane.ERROR_MESSAGE);
        }
        refresh();

        nameField.setText("");
        dateField.setText("");

    }

}
