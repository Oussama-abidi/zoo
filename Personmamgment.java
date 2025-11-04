import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Personmamgment extends JFrame {
    private JButton addVisitorButton;
    private JButton addStaffButton;

    private Listvisitor listvisitor; // Visitor List
    private Liststaff liststaff;     // Staff List

    public Personmamgment() {
        listvisitor = new Listvisitor(); // Initialize the visitor list
        liststaff = new Liststaff();     // Initialize the staff list

        setTitle("Zoo Management System");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Buttons for managing visitors and staff
        addVisitorButton = new JButton("Add Visitor");
        addStaffButton = new JButton("Add Staff");

        // Add action listeners
        addVisitorButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openAddVisitorDialog();
            }
        });

        addStaffButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openAddStaffDialog();
            }
        });

        // Add components to frame
        add(addVisitorButton);
        add(addStaffButton);

        setVisible(true);
    }

    // Dialog for adding a visitor
    private void openAddVisitorDialog() {
        JDialog dialog = new JDialog(this, "Add Visitor", true);
        dialog.setLayout(new GridLayout(6, 2));
        dialog.setSize(400, 300);

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();

        JLabel ageLabel = new JLabel("Age:");
        JTextField ageField = new JTextField();

        JLabel genderLabel = new JLabel("Gender:");
        JTextField genderField = new JTextField();

        JLabel ticketNumberLabel = new JLabel("Ticket Number:");
        JTextField ticketNumberField = new JTextField();

        JLabel durationLabel = new JLabel("Duration (hrs):");
        JTextField durationField = new JTextField();

        JButton saveButton = new JButton("Save");

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                String gender = genderField.getText();
                String ticketNumber = ticketNumberField.getText();
                double duration = Double.parseDouble(durationField.getText());

                Visitor visitor = new Visitor(name, age, gender, ticketNumber, duration);
                listvisitor.addVisitor(visitor);
                JOptionPane.showMessageDialog(dialog, "Visitor added successfully!");
                dialog.dispose();
            }
        });

        dialog.add(nameLabel);
        dialog.add(nameField);
        dialog.add(ageLabel);
        dialog.add(ageField);
        dialog.add(genderLabel);
        dialog.add(genderField);
        dialog.add(ticketNumberLabel);
        dialog.add(ticketNumberField);
        dialog.add(durationLabel);
        dialog.add(durationField);
        dialog.add(new JLabel()); 
        dialog.add(saveButton);

        dialog.setVisible(true);
    }
    private void openAddStaffDialog() {
        JDialog dialog = new JDialog(this, "Add Staff", true);
        dialog.setLayout(new GridLayout(7, 2));
        dialog.setSize(400, 300);

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();

        JLabel ageLabel = new JLabel("Age:");
        JTextField ageField = new JTextField();

        JLabel genderLabel = new JLabel("Gender:");
        JTextField genderField = new JTextField();

        JLabel jobTitleLabel = new JLabel("Job Title:");
        JTextField jobTitleField = new JTextField();

        JLabel salaryLabel = new JLabel("Salary:");
        JTextField salaryField = new JTextField();

        JLabel shiftTimingLabel = new JLabel("Shift Timing:");
        JTextField shiftTimingField = new JTextField();

        JLabel idLabel = new JLabel("Staff ID:");
        JTextField idField = new JTextField();

        JButton saveButton = new JButton("Save");

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                String gender = genderField.getText();
                String jobTitle = jobTitleField.getText();
                double salary = Double.parseDouble(salaryField.getText());
                String shiftTiming = shiftTimingField.getText();
                int id = Integer.parseInt(idField.getText());

                Staff staff = new Staff(name, age, gender, jobTitle, salary, shiftTiming, id);
                liststaff.addStaff(staff);
                JOptionPane.showMessageDialog(dialog, "Staff added successfully!");
                dialog.dispose();
            }
        });

        dialog.add(nameLabel);
        dialog.add(nameField);
        dialog.add(ageLabel);
        dialog.add(ageField);
        dialog.add(genderLabel);
        dialog.add(genderField);
        dialog.add(jobTitleLabel);
        dialog.add(jobTitleField);
        dialog.add(salaryLabel);
        dialog.add(salaryField);
        dialog.add(shiftTimingLabel);
        dialog.add(shiftTimingField);
        dialog.add(idLabel);
        dialog.add(idField);
        dialog.add(new JLabel());
        dialog.add(saveButton);
        dialog.setVisible(true);
    }
}