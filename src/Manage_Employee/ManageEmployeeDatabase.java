package Manage_Employee;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.*;



public class ManageEmployeeDatabase extends JFrame implements ActionListener {

    JLabel l1;
    JTextField t1, t2, t3, t4;
    JPasswordField p1;
    JComboBox<String> cb1;
    JButton b1, b2, b3, b4;
    JTable table;
    DefaultTableModel model;
    JPanel formPanel, tablePanel;

    public ManageEmployeeDatabase() {
        setTitle("MANAGE EMPLOYEE");
        setLayout(new BorderLayout());

        // Left Panel: Employee Form
        formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // Title
        l1 = new JLabel("MANAGE EMPLOYEE");
        l1.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        formPanel.add(l1, gbc);

        // Employee Name
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        formPanel.add(new JLabel("EMPLOYEE NAME"), gbc);
        t1 = new JTextField(15);
        gbc.gridx = 1;
        formPanel.add(t1, gbc);

        // Mobile Number
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("MOBILE NUMBER"), gbc);
        t2 = new JTextField(15);
        gbc.gridx = 1;
        formPanel.add(t2, gbc);

        // Email
        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("EMAIL"), gbc);
        t3 = new JTextField(15);
        gbc.gridx = 1;
        formPanel.add(t3, gbc);

        // Address
        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(new JLabel("CITY"), gbc);
        t4 = new JTextField(30);
        gbc.gridx = 1;
        formPanel.add(t4, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 5;
        formPanel.add(new JLabel("PASSWORD"), gbc);
        p1 = new JPasswordField(15);
        gbc.gridx = 1;
        formPanel.add(p1, gbc);

        // Status
        gbc.gridx = 0;
        gbc.gridy = 6;
        formPanel.add(new JLabel("STATUS"), gbc);
        cb1 = new JComboBox<>(new String[]{"ACTIVE", "INACTIVE"});
        gbc.gridx = 1;
        formPanel.add(cb1, gbc);

        // Buttons
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        b1 = new JButton("SAVE");
        b2 = new JButton("UPDATE");
        b3 = new JButton("RESET");
        b4 = new JButton("CLOSE");

        buttonPanel.add(b1);
        buttonPanel.add(b2);
        buttonPanel.add(b3);
        buttonPanel.add(b4);
        formPanel.add(buttonPanel, gbc);

        // Table Panel
        tablePanel = new JPanel(new BorderLayout());
        model = new DefaultTableModel(new String[]{"Name", "Mobile", "Email", "Address", "Status"}, 0);
        table = new JTable(model);
        JScrollPane tableScroll = new JScrollPane(table);
        tablePanel.add(tableScroll, BorderLayout.CENTER);

        // Split Pane
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, tablePanel, formPanel);
        splitPane.setDividerLocation(500);
        add(splitPane, BorderLayout.CENTER);

        // Action Listeners
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        // Load Data from Database
        loadEmployeeData();

        // Window settings
        setSize(1400, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == b1) {
            if (t1.getText().equals("") && t2.getText().equals("") && t3.getText().equals("") && t4.getText().equals("") && new String(p1.getPassword()).equals("")) {
                JOptionPane.showMessageDialog(this, "PLEASE FILL ALL REQUIRED DETAILS !!!");
            } else if (t1.getText().equals("") || t2.getText().equals("") || t3.getText().equals("") || t4.getText().equals("") || new String(p1.getPassword()).equals("")) {
                JOptionPane.showMessageDialog(this, "PLEASE FILL REMAINING DETAILS !!!");
            } else {
                saveEmployeeData();
            }
        }
        if (ae.getSource() == b2) {
            tableManagedEmployeeClicked();
        }
        if (ae.getSource() == b3) {
            updateButton();
            resetButton();
        }
        if (ae.getSource() == b4) {
            setVisible(false);
        }
    }

    public void saveEmployeeData() {
        String Employee_Name = t1.getText();
        String Mobile_number = t2.getText();
        String Email_ID = t3.getText();
        String Employee_Address = t4.getText();
        String Employee_Password = new String(p1.getPassword());
        String Employee_Status = (String) cb1.getSelectedItem();

        if (!Mobile_number.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(this, "MOBILE NUMBER SHOULD BE 10 DIGITS");
            b1.setEnabled(false);
            return;
        } else {
            b1.setEnabled(true);
        }

        String url = "jdbc:mysql://localhost:3306/scm_java_project";
        String username = "root";
        String password = "";

        String query = "INSERT INTO manageemployee (EmployeeName, MobileNumber, Email, Address, Password, Status) VALUES (?, ?, ?, ?, ?, ?)";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection(url, username, password);
            PreparedStatement ps = c.prepareStatement(query);
            ps.setString(1, Employee_Name);
            ps.setString(2, Mobile_number);
            ps.setString(3, Email_ID);
            ps.setString(4, Employee_Address);
            ps.setString(5, Employee_Password);
            ps.setString(6, Employee_Status);

            ps.executeUpdate();
            ps.close();
            c.close();

            JOptionPane.showMessageDialog(this, "DATA SAVED SUCCESSFULLY !!");

            // Reload the updated data
            loadEmployeeData();

        } catch (ClassNotFoundException ce) {
            System.err.println("JDBC Driver not found: " + ce.getMessage());
        } catch (SQLException se) {
            System.err.println("SQL Error: " + se.getMessage());
        }
        t1.setText("");
        t2.setText("");
        t3.setText("");
        t4.setText("");
        p1.setText("");
        cb1.setSelectedIndex(0);
    }

    private void loadEmployeeData() {
        String url = "jdbc:mysql://localhost:3306/scm_java_project";
        String username = "root";
        String password = "";
        String query = "SELECT EmployeeName, MobileNumber, Email, Address, Status FROM manageemployee";

        model.setRowCount(0); // Clear existing rows

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection(url, username, password);
            Statement st = c.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {

                String name = rs.getString("EmployeeName");
                String mobile = rs.getString("MobileNumber");
                String email = rs.getString("Email");
                String address = rs.getString("Address");
                String status = rs.getString("Status");

                model.addRow(new Object[]{name, mobile, email, address, status});
            }

            rs.close();
            st.close();
            c.close();

        } catch (ClassNotFoundException ce) {
            System.err.println("JDBC Driver not found: " + ce.getMessage());
        } catch (SQLException se) {
            System.err.println("SQL Error: " + se.getMessage());
        }
    }

    public void tableManagedEmployeeClicked() {
        int index = table.getSelectedRow();

        if (index == -1) {
            JOptionPane.showMessageDialog(this, "PLEASE SELECT A ROW FIRST !!!");
            return;
        }

        TableModel model = table.getModel();

        String name = model.getValueAt(index, 0).toString();
        t1.setText(name);

        String mob_no = model.getValueAt(index, 1).toString();
        t2.setText(mob_no);

        String email = model.getValueAt(index, 2).toString();
        t3.setText(email);

        String address = model.getValueAt(index, 3).toString();
        t4.setText(address);

        String status = model.getValueAt(index, 4).toString();
        cb1.setSelectedItem(status);

        // Store the original email before making changes
        String originalEmail = email;

        // Disable SAVE button & make password field read-only
        p1.setEditable(false);
        p1.setBackground(Color.BLACK);
        p1.setText("");

        b1.setEnabled(false); // Disable SAVE button
        b2.setEnabled(true);  // Enable UPDATE button

    }

    public void updateButton() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            return;
        }

        String Employee_Name = t1.getText();
        String Mobile_number = t2.getText();
        String Email_ID = t3.getText();
        String Employee_Address = t4.getText();
        String Employee_Status = (String) cb1.getSelectedItem();

        if (!Mobile_number.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(this, "MOBILE NUMBER SHOULD BE 10 DIGITS");
            b1.setEnabled(false);
            return;
        } else {
            b1.setEnabled(true);
        }

        // Get the original email from the selected row before any changes
        String originalEmail = model.getValueAt(selectedRow, 2).toString(); // Email column index is 2

        String url = "jdbc:mysql://localhost:3306/scm_java_project";
        String username = "root";
        String password = "";

        // Corrected query: Update using the original email
        String query = "UPDATE manageemployee SET EmployeeName=?, MobileNumber=?, Email=?, Address=?, Status=? WHERE Email=?";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection(url, username, password);
            PreparedStatement ps = c.prepareStatement(query);
            ps.setString(1, Employee_Name);
            ps.setString(2, Mobile_number);
            ps.setString(3, Email_ID);
            ps.setString(4, Employee_Address);
            ps.setString(5, Employee_Status);
            ps.setString(6, originalEmail); // Use original email to find the correct record

            int rowsUpdated = ps.executeUpdate();
            ps.close();
            c.close();

            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(this, "DATA UPDATED SUCCESSFULLY !!");
                loadEmployeeData(); 
                resetButton(); 
            } else {
                JOptionPane.showMessageDialog(this, "UPDATE FAILED: EMPLOYEE NOT FOUND !!!");
            }

        } catch (ClassNotFoundException ce) {
            System.err.println("JDBC Driver not found: " + ce.getMessage());
        } catch (SQLException se) {
            System.err.println("SQL Error: " + se.getMessage());
        }
    }

    public void resetButton() {
        t1.setText("");
        t2.setText("");
        t3.setText("");
        t4.setText("");
        p1.setText("");
        p1.setEditable(true);
        p1.setBackground(Color.WHITE);
        cb1.setSelectedIndex(0);

        // Enable SAVE button again and disable UPDATE
        b1.setEnabled(true);
        b2.setEnabled(true);

    }

}
