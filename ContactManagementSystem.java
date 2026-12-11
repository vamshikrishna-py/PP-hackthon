

package contact.management.system;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class ContactManagementSystem extends JFrame implements ActionListener {

    JLabel titleLabel;

    JTextField idField, nameField, phoneField, altPhoneField;
    JTextField emailField, dobField, addressField, cityField;
    JTextField companyField, searchField;

    JComboBox<String> genderBox;

    JButton addButton, searchButton, updateButton;
    JButton deleteButton, clearButton;

    JTable contactTable;
    DefaultTableModel model;

    ArrayList<Contact> contacts = new ArrayList<>();

    public ContactManagementSystem() {

        setTitle("Contact Management System");
        setSize(1150, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(Color.WHITE);

        // Title
        titleLabel = new JLabel(
                "CONTACT MANAGEMENT SYSTEM", JLabel.CENTER);

        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        titleLabel.setForeground(Color.BLUE);

        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(11, 2, 10, 10));

        inputPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 30, 15, 30));

        idField = new JTextField();
        nameField = new JTextField();
        phoneField = new JTextField();
        altPhoneField = new JTextField();
        emailField = new JTextField();
        dobField = new JTextField();
        addressField = new JTextField();
        cityField = new JTextField();
        companyField = new JTextField();
        searchField = new JTextField();

        String[] genders = {"Select Gender", "Male", "Female", "Other"};
        genderBox = new JComboBox<>(genders);

        inputPanel.add(new JLabel("Contact ID:"));
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Phone Number:"));
        inputPanel.add(phoneField);

        inputPanel.add(new JLabel("Alternate Phone:"));
        inputPanel.add(altPhoneField);

        inputPanel.add(new JLabel("Email:"));
        inputPanel.add(emailField);

        inputPanel.add(new JLabel("Gender:"));
        inputPanel.add(genderBox);

        inputPanel.add(new JLabel("Date of Birth:"));
        inputPanel.add(dobField);

        inputPanel.add(new JLabel("Address:"));
        inputPanel.add(addressField);

        inputPanel.add(new JLabel("City:"));
        inputPanel.add(cityField);

        inputPanel.add(new JLabel("Company Name:"));
        inputPanel.add(companyField);

        inputPanel.add(new JLabel("Search ID / Name / Phone:"));
        inputPanel.add(searchField);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());

        addButton = new JButton("Add Contact");
        searchButton = new JButton("Search");
        updateButton = new JButton("Update");
        deleteButton = new JButton("Delete");
        clearButton = new JButton("Clear");

        buttonPanel.add(addButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        // Table
        model = new DefaultTableModel();

        String[] columns = {
            "ID", "Name", "Phone", "Alternate Phone",
            "Email", "Gender", "DOB", "Address",
            "City", "Company"
        };

        for (String column : columns) {
            model.addColumn(column);
        }

        contactTable = new JTable(model);
        contactTable.setRowHeight(25);
        contactTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        JScrollPane tableScroll = new JScrollPane(contactTable);

        // Center Panel
        JPanel centerPanel = new JPanel(new BorderLayout());

        centerPanel.add(inputPanel, BorderLayout.NORTH);
        centerPanel.add(tableScroll, BorderLayout.CENTER);
        centerPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        add(mainPanel);

        // Button Actions
        addButton.addActionListener(this);
        searchButton.addActionListener(this);
        updateButton.addActionListener(this);
        deleteButton.addActionListener(this);
        clearButton.addActionListener(this);

        // Select Table Row
        contactTable.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent e) {

                int row = contactTable.getSelectedRow();

                if (row >= 0) {
                    loadContact(row);
                }
            }
        });
    }

    // ACTION PERFORMED
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addButton) {
            addContact();
        }

        else if (e.getSource() == searchButton) {
            searchContact();
        }

        else if (e.getSource() == updateButton) {
            updateContact();
        }

        else if (e.getSource() == deleteButton) {
            deleteContact();
        }

        else if (e.getSource() == clearButton) {
            clearFields();
        }
    }

    // GET INPUT VALUES
    String[] getInputValues() {

        return new String[] {
            idField.getText().trim(),
            nameField.getText().trim(),
            phoneField.getText().trim(),
            altPhoneField.getText().trim(),
            emailField.getText().trim(),
            genderBox.getSelectedItem().toString(),
            dobField.getText().trim(),
            addressField.getText().trim(),
            cityField.getText().trim(),
            companyField.getText().trim()
        };
    }

    // ADD CONTACT
    void addContact() {

        String[] data = getInputValues();

        if (data[0].isEmpty() || data[1].isEmpty()
                || data[2].isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Contact ID, Name and Phone are required!");

            return;
        }

        if (data[5].equals("Select Gender")) {

            JOptionPane.showMessageDialog(this,
                    "Please select Gender!");

            return;
        }

        for (Contact c : contacts) {

            if (c.id.equals(data[0]) || c.phone.equals(data[2])) {

                JOptionPane.showMessageDialog(this,
                        "Contact ID or Phone Number already exists!");

                return;
            }
        }

        Contact c = new Contact(data);

        contacts.add(c);

        model.addRow(data);

        JOptionPane.showMessageDialog(this,
                "Contact Added Successfully!");

        clearFields();
    }

    // SEARCH CONTACT
    void searchContact() {

        String search = searchField.getText().trim();

        if (search.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Enter ID, Name or Phone Number!");

            return;
        }

        for (int i = 0; i < contacts.size(); i++) {

            Contact c = contacts.get(i);

            if (c.id.equalsIgnoreCase(search)
                    || c.name.equalsIgnoreCase(search)
                    || c.phone.equalsIgnoreCase(search)) {

                contactTable.setRowSelectionInterval(i, i);

                contactTable.scrollRectToVisible(
                        contactTable.getCellRect(i, 0, true));

                loadContact(i);

                JOptionPane.showMessageDialog(this,
                        "Contact Found Successfully!");

                return;
            }
        }

        JOptionPane.showMessageDialog(this,
                "Contact Not Found!");
    }

    // LOAD CONTACT INTO FIELDS
    void loadContact(int row) {

        for (int i = 0; i < 5; i++) {
            JTextField[] fields = {
                idField, nameField, phoneField,
                altPhoneField, emailField
            };

            fields[i].setText(
                    model.getValueAt(row, i).toString());
        }

        genderBox.setSelectedItem(
                model.getValueAt(row, 5).toString());

        dobField.setText(model.getValueAt(row, 6).toString());
        addressField.setText(model.getValueAt(row, 7).toString());
        cityField.setText(model.getValueAt(row, 8).toString());
        companyField.setText(model.getValueAt(row, 9).toString());
    }

    // UPDATE CONTACT
    void updateContact() {

        int row = contactTable.getSelectedRow();

        if (row < 0) {

            JOptionPane.showMessageDialog(this,
                    "Please select a contact to update!");

            return;
        }

        String[] data = getInputValues();

        if (data[0].isEmpty() || data[1].isEmpty()
                || data[2].isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "ID, Name and Phone are required!");

            return;
        }

        if (data[5].equals("Select Gender")) {

            JOptionPane.showMessageDialog(this,
                    "Please select Gender!");

            return;
        }

        for (int i = 0; i < contacts.size(); i++) {

            if (i != row &&
                    (contacts.get(i).id.equals(data[0])
                    || contacts.get(i).phone.equals(data[2]))) {

                JOptionPane.showMessageDialog(this,
                        "ID or Phone Number already exists!");

                return;
            }
        }

        Contact c = contacts.get(row);

        c.setData(data);

        for (int i = 0; i < data.length; i++) {

            model.setValueAt(data[i], row, i);
        }

        JOptionPane.showMessageDialog(this,
                "Contact Updated Successfully!");

        clearFields();
    }

    // DELETE CONTACT
    void deleteContact() {

        int row = contactTable.getSelectedRow();

        if (row < 0) {

            JOptionPane.showMessageDialog(this,
                    "Please select a contact to delete!");

            return;
        }

        int choice = JOptionPane.showConfirmDialog(this,
                "Do you want to delete this contact?",
                "Delete Contact",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {

            contacts.remove(row);

            model.removeRow(row);

            JOptionPane.showMessageDialog(this,
                    "Contact Deleted Successfully!");

            clearFields();
        }
    }

    // CLEAR ALL INPUT FIELDS
    void clearFields() {

        idField.setText("");
        nameField.setText("");
        phoneField.setText("");
        altPhoneField.setText("");
        emailField.setText("");
        dobField.setText("");
        addressField.setText("");
        cityField.setText("");
        companyField.setText("");

        genderBox.setSelectedIndex(0);

        searchField.setText("");

        contactTable.clearSelection();
    }

    // CONTACT CLASS
    class Contact {

        String id, name, phone, altPhone;
        String email, gender, dob, address, city, company;

        Contact(String[] data) {
            setData(data);
        }

        void setData(String[] data) {

            id = data[0];
            name = data[1];
            phone = data[2];
            altPhone = data[3];
            email = data[4];
            gender = data[5];
            dob = data[6];
            address = data[7];
            city = data[8];
            company = data[9];
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new ContactManagementSystem().setVisible(true);

        });
    }
}
