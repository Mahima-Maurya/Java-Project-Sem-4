
 
package Manage_Customer;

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

public class ManageCustomerDatabase extends JFrame implements ActionListener{
    
    JLabel l1,l2,l3,l4;
    JTextField t1,t2,t3,t4;
     JButton b1, b2, b3, b4;
    JTable CustomerTable;
    DefaultTableModel CustomerTableModel;
    JPanel formPanel, tablePanel;
    
    public ManageCustomerDatabase(){
        setTitle("MANAGE CUSTOMER");
          setLayout(new BorderLayout());
          
        formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        l1 = new JLabel("MANAGE CUSTOMER");
        l1.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        formPanel.add(l1, gbc);

       
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        formPanel.add(new JLabel("CUSTOMER NAME"), gbc);
        t1 = new JTextField(15);
        gbc.gridx = 1;
        formPanel.add(t1, gbc);

        
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("MOBILE NUMBER"), gbc);
        t2 = new JTextField(15);
        gbc.gridx = 1;
        formPanel.add(t2, gbc);

      
        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("EMAIL"), gbc);
        t3 = new JTextField(15);
        gbc.gridx = 1;
        formPanel.add(t3, gbc);

        
        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(new JLabel("CITY"), gbc);
        t4 = new JTextField(30);
        gbc.gridx = 1;
        formPanel.add(t4, gbc);

        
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
        
        tablePanel = new JPanel(new BorderLayout());
        CustomerTableModel = new DefaultTableModel(new String[]{"Name", "Mobile", "Email", "City"}, 0);
        CustomerTable = new JTable(CustomerTableModel);
        JScrollPane tableScroll = new JScrollPane(CustomerTable);
        tablePanel.add(tableScroll, BorderLayout.CENTER);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, tablePanel, formPanel);
        splitPane.setDividerLocation(500);
        add(splitPane, BorderLayout.CENTER);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        
        setSize(1400, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == b1) {
            if (t1.getText().equals("") && t2.getText().equals("") && t3.getText().equals("") && t4.getText().equals("")) {
                JOptionPane.showMessageDialog(this, "PLEASE FILL ALL REQUIRED DETAILS !!!");
            } else if (t1.getText().equals("") || t2.getText().equals("") || t3.getText().equals("") || t4.getText().equals("")) {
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
        String Customer_Name = t1.getText();
        String Mobile_number = t2.getText();
        String Email_ID = t3.getText();
        String Customer_Address = t4.getText();
        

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

        String query = "INSERT INTO manage_customer (customerName, mobileNumber, email, address) VALUES (?, ?, ?, ?)";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection(url, username, password);
            PreparedStatement ps = c.prepareStatement(query);
            ps.setString(1, Customer_Name);
            ps.setString(2, Mobile_number);
            ps.setString(3, Email_ID);
            ps.setString(4, Customer_Address);

            ps.executeUpdate();
            ps.close();
            c.close();

            JOptionPane.showMessageDialog(this, "DATA SAVED SUCCESSFULLY !!");

            loadCustomerData();

        } catch (ClassNotFoundException ce) {
            System.err.println("JDBC Driver not found: " + ce.getMessage());
        } catch (SQLException se) {
            System.err.println("SQL Error: " + se.getMessage());
        }
        t1.setText("");
        t2.setText("");
        t3.setText("");
        t4.setText("");
    }
    public void loadCustomerData() {
        String url = "jdbc:mysql://localhost:3306/scm_java_project";
        String username = "root";
        String password = "";
        String query = "SELECT customerName, mobileNumber, email, address FROM manage_customer";

        CustomerTableModel.setRowCount(0); 

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection(url, username, password);
            Statement st = c.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {

                String name = rs.getString("customerName");
                String mobile = rs.getString("mobileNumber");
                String email = rs.getString("email");
                String address = rs.getString("address");

                CustomerTableModel.addRow(new Object[]{name, mobile, email, address});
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
        int index = CustomerTable.getSelectedRow();

        if (index == -1) {
            JOptionPane.showMessageDialog(this, "PLEASE SELECT A ROW FIRST !!!");
            return;
        }

        TableModel model = CustomerTable.getModel();

        String name = model.getValueAt(index, 0).toString();
        t1.setText(name);

        String mob_no = model.getValueAt(index, 1).toString();
        t2.setText(mob_no);

        String email = model.getValueAt(index, 2).toString();
        t3.setText(email);

        String address = model.getValueAt(index, 3).toString();
        t4.setText(address);

        
        
        b1.setEnabled(false); 
        b2.setEnabled(true);  

    }

    public void updateButton() {
        int selectedRow = CustomerTable.getSelectedRow();
        if (selectedRow == -1) {
            return;
        }

        String Customer_Name = t1.getText();
        String Mobile_number = t2.getText();
        String Email_ID = t3.getText();
        String Customer_Address = t4.getText();
        

        if (!Mobile_number.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(this, "MOBILE NUMBER SHOULD BE 10 DIGITS");
            b1.setEnabled(false);
            return;
        } else {
            b1.setEnabled(true);
        }

        String originalEmail = CustomerTableModel.getValueAt(selectedRow, 2).toString(); // Email column index is 2

        String url = "jdbc:mysql://localhost:3306/scm_java_project";
        String username = "root";
        String password = "";

       
        String query = "UPDATE manage_customer SET customerName=?, mobileNumber=?, email=?, address=? WHERE email=?";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection(url, username, password);
            PreparedStatement ps = c.prepareStatement(query);
            ps.setString(1, Customer_Name);
            ps.setString(2, Mobile_number);
            ps.setString(3, Email_ID);
            ps.setString(4, Customer_Address);
            ps.setString(6, originalEmail); // Using original email for where clause

            int rowsUpdated = ps.executeUpdate();
            ps.close();
            c.close();

            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(this, "DATA UPDATED SUCCESSFULLY !!");
                loadCustomerData();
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

      
        b1.setEnabled(true);
        b2.setEnabled(true);

    }
}
