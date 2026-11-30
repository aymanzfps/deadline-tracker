import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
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
    private JTable table;

    public DeadlineWindow(DeadlineList deadlineList) {
        this.deadlineList = deadlineList;
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String[] columns = {"Tasks", "Due Date", "Days Left"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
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
                long daysLeft = (long) model.getValueAt(modelRow, 2);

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
        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Delete");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(inputPanel, BorderLayout.CENTER);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addDeadline());
        editButton.addActionListener(e -> editDeadline());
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

    private Deadline readDeadline(String name, String dateText) {
        name = name.trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Name cannot be blank", "Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }

        try {
            LocalDate date = LocalDate.parse(dateText.trim());
            return new Deadline(name, date);
        } catch (DateTimeException e) {
            JOptionPane.showMessageDialog(frame, "Please enter the date as YYYY-MM-DD (e.g. 2026-12-05).", "Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    public void addDeadline() {
        Deadline deadline = readDeadline(nameField.getText(), dateField.getText());
        if (deadline == null) {
            return;
        }

        deadlineList.add(deadline);
        deadlineList.sort();
        saveAndRefresh();

        nameField.setText("");
        dateField.setText("");
    }

    private void editDeadline() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(frame, "Select a deadline to edit first");
            return;
        }

        int modelRow = table.convertRowIndexToModel(row);
        Deadline selected = deadlineList.getDeadlines().get(modelRow);

        String newName = JOptionPane.showInputDialog(frame, "New name:", selected.getName());
        if (newName == null) {
            return;
        }

        String newDate = JOptionPane.showInputDialog(frame,
                "New due date (YYYY-MM-DD):", selected.getDue().toString());
        if (newDate == null) {
            return;
        }

        Deadline updated = readDeadline(newName, newDate);
        if (updated == null) {
            return;
        }

        deadlineList.remove(selected);
        deadlineList.add(updated);
        deadlineList.sort();
        saveAndRefresh();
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
        saveAndRefresh();
    }

    private void saveAndRefresh() {
        if (!deadlineList.save()) {
            JOptionPane.showMessageDialog(frame, "File could not be saved","Error", JOptionPane.ERROR_MESSAGE);
        }
        refresh();
    }
}