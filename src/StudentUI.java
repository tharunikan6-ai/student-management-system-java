import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class StudentUI extends JFrame {

    JTextField nameField, emailField, courseField;
    JButton addBtn;
    JTable table;
    DefaultTableModel model;

    public StudentUI() {

        setTitle("Student Management System");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Add Student"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Name
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Name:"), gbc);

        gbc.gridx = 1;
        nameField = new JTextField(20);
        formPanel.add(nameField, gbc);

        // Email
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Email:"), gbc);

        gbc.gridx = 1;
        emailField = new JTextField(20);
        formPanel.add(emailField, gbc);

        // Course
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Course:"), gbc);

        gbc.gridx = 1;
        courseField = new JTextField(20);
        formPanel.add(courseField, gbc);

        // Button
        gbc.gridx = 1; gbc.gridy = 3;
        addBtn = new JButton("Add Student");
        formPanel.add(addBtn, gbc);

        // Table
        model = new DefaultTableModel(
                new String[]{"ID", "Name", "Email", "Course"}, 0
        );

        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);

        // Add Action
        addBtn.addActionListener(e -> {
            Student s = new Student(
                    nameField.getText(),
                    emailField.getText(),
                    courseField.getText()
            );

            StudentDAO.addStudent(s);
            loadTable();
        });

        loadTable();
        setVisible(true);
    }

    void loadTable() {
        model.setRowCount(0);

        for (Student s : StudentDAO.getAllStudents()) {
            model.addRow(new Object[]{
                    s.getId(),
                    s.getName(),
                    s.getEmail(),
                    s.getCourse()
            });
        }
    }

    public static void main(String[] args) {
        new StudentUI();
    }
}