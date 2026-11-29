import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.DateTimeException;
import java.time.LocalDate;
import javax.swing.table.DefaultTableCellRenderer;

public class DeadlineWindow {
    private JFrame frame = new JFrame("Deadline Tracker");
    private DeadlineList deadlineList;
    private DefaultTableModel model;
    private JTextField nameField;
    private JTextField dateField;
    private JTable table;

    public DeadlineWindow(DeadlineList deadlineList) {
        this.deadlineList = deadlineList;
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String[] columns = {"Tasks", "Due Date", "Days Left"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {
                Component cell = super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);

                if (isSelected) {
                    return cell;
                }

                int modelRow = table.convertRowIndexToModel(row);
                long daysLeft = (long) table.getModel().getValueAt(modelRow, 2);

                if (daysLeft < 7) {
                    cell.setBackground(new Color(255, 200, 200));
                } else if (daysLeft < 30) {
                    cell.setBackground(new Color(255, 245, 180));
                } else {
                    cell.setBackground(new Color(200, 240, 200));
                }

                return cell;
            }
        });
        frame.add(new JScrollPane(table), BorderLayout.CENTER);

        nameField = new JTextField(10);
        dateField = new JTextField(10);

        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Due (YYYY-MM-DD):"));
        inputPanel.add(dateField);

        JButton addButton = new JButton("Add Deadline");
        JButton deleteButton = new JButton("Delete");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(inputPanel, BorderLayout.CENTER);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addDeadline());
        deleteButton.addActionListener(e -> deleteDeadline());

        refresh();
        frame.setVisible(true);
    }

    public void refresh() {
        model.setRowCount(0);
        for (Deadline d : deadlineList.getDeadlines()) {
            model.addRow(new Object[]{d.getName(), d.getDue(), d.daysLeft()});
        }
    }

    public void addDeadline() {
        String name = nameField.getText().trim();
        String dateString = dateField.getText().trim();
        LocalDate date;

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Name cannot be blank",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            date = LocalDate.parse(dateString);
        } catch (DateTimeException e) {
            JOptionPane.showMessageDialog(frame,
                    "Please enter the date as YYYY-MM-DD (e.g. 2026-12-05).",
                    "Error", JOptionPane.ERROR_MESSAGE);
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

    private void deleteDeadline() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(frame, "Select a deadline to delete first");
            return;
        }

        int modelRow = table.convertRowIndexToModel(row);
        Deadline selected = deadlineList.getDeadlines().get(modelRow);
        deadlineList.remove(selected);

        if (!deadlineList.save()) {
            JOptionPane.showMessageDialog(frame, "File could not be saved", "Error", JOptionPane.ERROR_MESSAGE);
        }

        refresh();
    }
}