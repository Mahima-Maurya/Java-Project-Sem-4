package Manage_Category;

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

public class ManageCategoryDatabase extends JFrame implements ActionListener {

    JLabel l1, l2;
    JTextField t1;
    JPanel formPanel, tablePanel;
    JButton b1, b2, b3, b4;
    DefaultTableModel model;
    JTable table;

    public ManageCategoryDatabase() {
        setTitle("MANAGE CATEGORY");
        setLayout(new BorderLayout());

        formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        l1 = new JLabel("MANAGE CATEGORY");
        l1.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(l1, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        l2 = new JLabel("ENTER NAME");
        formPanel.add(l2, gbc);
        t1 = new JTextField(15);
        gbc.gridx = 1;
        formPanel.add(t1, gbc);

        gbc.gridx = 0;
        gbc.gridy = 0x7;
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
        model = new DefaultTableModel(new String[]{"Id", "Name"}, 0);
        table = new JTable(model);
        JScrollPane tableScroll = new JScrollPane(table);
        tablePanel.add(tableScroll, BorderLayout.CENTER);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, tablePanel, formPanel);
        splitPane.setDividerLocation(500);
        add(splitPane, BorderLayout.CENTER);

        b1.addActionListener(this);
        showCategoryData();
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);

        setSize(1400, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        setLocationRelativeTo(null);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == b1) {
            if (t1.getText().equals("")) {
                JOptionPane.showMessageDialog(this, "PLEASE FILL DETAILS !!!");
            } else {
                saveCategoryData();
                showCategoryData();
            }
        }
        if (ae.getSource() == b2) {
            tableManageCategoryClicked();
        }
        if (ae.getSource() == b3) {
            updateButton();
            resetButton();
        }
        if (ae.getSource() == b4) {
            setVisible(false);
        }

    }

    public void saveCategoryData() {
        int id = 0;
        String Name = t1.getText();

        String url = "jdbc:mysql://localhost:3306/scm_java_project";
        String username = "root";
        String password = "";

        String query = "INSERT INTO manage_category(ids ,name) VALUES(?,?)";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection(url, username, password);
            PreparedStatement ps = c.prepareStatement(query);
            ps.setInt(1, id);
            ps.setString(2, Name);

            ps.executeUpdate();
            ps.close();
            c.close();

            JOptionPane.showMessageDialog(this, "DATA SAVED SUCCESSFULLY !!");
        } catch (ClassNotFoundException ce) {
            System.err.println("JDBC Driver not found : " + ce.getMessage());
        } catch (SQLException se) {
            System.err.println("SQL Error : " + se.getMessage());
        }
        t1.setText("");
    }

    public void showCategoryData() {
        String url = "jdbc:mysql://localhost:3306/scm_java_project";
        String username = "root";
        String password = "";
        String query = "SELECT ids,name FROM manage_category";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection(url, username, password);
            Statement st = c.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                String id = rs.getString("ids");
                String name = rs.getString("name");

                model.addRow(new Object[]{id, name});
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

    public void tableManageCategoryClicked() {
        int index = table.getSelectedRow();

        if (index == -1) {
            JOptionPane.showMessageDialog(this, "PLEASE SELECT A ROW FIRST !!!");
            return;
        }
        TableModel model = table.getModel();
        String name = model.getValueAt(index, 1).toString();
        t1.setText(name);

        b1.setEnabled(false);
        b2.setEnabled(true);
    }

    public void updateButton() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            return;
        }
        String originalId = table.getValueAt(selectedRow, 0).toString();
        String tname = t1.getText();

        String url = "jdbc:mysql://localhost:3306/scm_java_project";
        String username = "root";
        String password = "";

        String query = "UPDATE manage_category SET name=? WHERE ids=?";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection(url, username, password);
            PreparedStatement ps = c.prepareStatement(query);

            ps.setString(1, tname);
            ps.setString(2, originalId);

            int rowsUpdated = ps.executeUpdate();
            ps.close();
            c.close();

            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(this, "DATA UPDATED SUCCESSFULLY !!!");
                showCategoryData();
                resetButton();
            } else {
                JOptionPane.showMessageDialog(this, "UPDATE FAILED !!!");
            }
        } catch (ClassNotFoundException ce) {
            System.err.println("JDBC Driver not found : " + ce.getMessage());
        } catch (SQLException se) {
            System.err.println("SQL Error :" + se.getMessage());
        }
    }

    public void resetButton() {
        t1.setText("");
        b1.setEnabled(true);
        b2.setEnabled(true);
    }
}
