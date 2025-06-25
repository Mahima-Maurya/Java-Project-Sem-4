package manage_product;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

public class ManageProductDatabase extends JFrame implements ActionListener {

    JLabel l1;
    JTextField t1, t2, t3, t4;
    JComboBox<String> cb1;
    JButton b1, b2, b3, b4;
    JTable ProductTable;
    DefaultTableModel model;
    JPanel PrdouctFormPanel, ProductTabelPanel;

    public ManageProductDatabase() {
        setTitle("MANAGE PRODUCT");
        setLayout(new BorderLayout());

        // Left Panel: PRODUCT TABLE PANEL
        ProductTabelPanel = new JPanel(new BorderLayout());
        model = new DefaultTableModel(new String[]{"Id", "NAME", "QUANTITY", "PRICE", "DESCRIPTION", "CATEGORY"}, 0);
        ProductTable = new JTable(model);
        JScrollPane ProductTableScroll = new JScrollPane(ProductTable);

        // Adding components to the ProductTablePanel
        ProductTabelPanel.add(new JLabel("PRODUCT RECORDS"), BorderLayout.NORTH);
        ProductTabelPanel.add(ProductTableScroll, BorderLayout.CENTER);

        // Right Panel: PRODUCT FORM
        PrdouctFormPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // Title
        l1 = new JLabel("MANAGE PRODUCT");
        l1.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        PrdouctFormPanel.add(l1, gbc);

        // PRODUCT NAME
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        PrdouctFormPanel.add(new JLabel("NAME"), gbc);
        t1 = new JTextField(20);
        gbc.gridx = 1;
        PrdouctFormPanel.add(t1, gbc);

        // QUANTITY
        gbc.gridx = 0;
        gbc.gridy = 2;
        PrdouctFormPanel.add(new JLabel("QUANTITY"), gbc);
        t2 = new JTextField(20);
        gbc.gridx = 1;
        PrdouctFormPanel.add(t2, gbc);

        // PRICE
        gbc.gridx = 0;
        gbc.gridy = 3;
        PrdouctFormPanel.add(new JLabel("PRICE"), gbc);
        t3 = new JTextField(20);
        gbc.gridx = 1;
        PrdouctFormPanel.add(t3, gbc);

        // DESCRIPTION
        gbc.gridx = 0;
        gbc.gridy = 4;
        PrdouctFormPanel.add(new JLabel("DESCRIPTION"), gbc);
        t4 = new JTextField(30);
        gbc.gridx = 1;
        PrdouctFormPanel.add(t4, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        PrdouctFormPanel.add(new JLabel("CATEGORY"), gbc);
        cb1 = new JComboBox<>();
        gbc.gridx = 1;
        PrdouctFormPanel.add(cb1, gbc);

        // BUTTONS PANEL
        gbc.gridx = 0;
        gbc.gridy = 6;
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
        PrdouctFormPanel.add(buttonPanel, gbc);

        // SPLIT PANE (Table on Left, Form on Right)
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, ProductTabelPanel, PrdouctFormPanel);
        splitPane.setDividerLocation(500);
        add(splitPane, BorderLayout.CENTER);

        // ACTION LISTENERS
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);

        // Load categories from database
        getAllCategories();

        //LOAD DATA FROM DATABASE 
        LoadProductData();

        //WINDOW SETTINGS
        setSize(1400, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        setLocationRelativeTo(null);
    }

    private void getAllCategories() {
        String url = "jdbc:mysql://localhost:3306/scm_java_project";
        String username = "root";
        String password = "";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection(url, username, password);
            Statement st = c.createStatement();
            ResultSet rs = st.executeQuery("SELECT name FROM manage_category");

            cb1.removeAllItems();
            while (rs.next()) {
                cb1.addItem(rs.getString("name"));
            }

            rs.close();
            st.close();
            c.close();
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(this, "JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
        }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == b1) {
            if (t1.getText().equals("") && t2.getText().equals("") && t3.getText().equals("") && t4.getText().equals("")) {
                JOptionPane.showMessageDialog(this, "PLEASE FILL ALL REQUIRED DETAILS !!!");
            } else if (t1.getText().equals("") || t2.getText().equals("") || t3.getText().equals("") || t4.getText().equals("")) {
                JOptionPane.showMessageDialog(this, "PLEASE FILL REMAINING DETAILS !!!");
            } else {
                saveProductData();
            }
        }
        if (ae.getSource() == b2) {
            TableManageProductClicked();
        }
        if (ae.getSource() == b3) {
            updateButton();
            resetButton();
        }
        if (ae.getSource() == b4) {
            setVisible(false);
        }
    }

    public void saveProductData() {
        String Product_Name = t1.getText();
        String Product_Quantity = t2.getText();
        String Product_Price = t3.getText();
        String Product_Description = t4.getText();
        String Product_Category = (String) cb1.getSelectedItem();

        String url = "jdbc:mysql://localhost:3306/scm_java_project";
        String username = "root";
        String password = "";

        String query = "INSERT INTO manage_product (Name , Quantity , Price , Description , CategoryName) VALUES (?, ?, ?, ?, ?)";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection(url, username, password);
            PreparedStatement ps = c.prepareStatement(query);
            ps.setString(1, Product_Name);
            ps.setString(2, Product_Quantity);
            ps.setString(3, Product_Price);
            ps.setString(4, Product_Description);
            ps.setString(5, Product_Category);

            ps.executeUpdate();
            ps.close();
            c.close();

            JOptionPane.showMessageDialog(this, "DATA SAVED SUCCESSFULLY !!");

            // Reload the updated data
            LoadProductData();

        } catch (ClassNotFoundException ce) {
            System.err.println("JDBC Driver not found: " + ce.getMessage());
        } catch (SQLException se) {
            System.err.println("SQL Error: " + se.getMessage());
        }
        t1.setText("");
        t2.setText("");
        t3.setText("");
        t4.setText("");
        cb1.setSelectedIndex(0);
    }

    public void LoadProductData() {
        String url = "jdbc:mysql://localhost:3306/scm_java_project";
        String username = "root";
        String password = "";

        String query = "SELECT ProductId,Name, Quantity, Price, Description, CategoryName FROM manage_product";
        model.setRowCount(0);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection(url, username, password);
            Statement st = c.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                String productId = rs.getString("ProductId");
                String ProductName = rs.getString("Name");
                String ProductQuantity = rs.getString("Quantity");
                String ProductPrice = rs.getString("Price");
                String ProductDescription = rs.getString("Description");
                String ProductCategoryName = rs.getString("CategoryName");

                model.addRow(new Object[]{productId, ProductName, ProductQuantity, ProductPrice, ProductDescription, ProductCategoryName});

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

    public void TableManageProductClicked() {
        int index = ProductTable.getSelectedRow();

        if (index == -1) {
            JOptionPane.showMessageDialog(this, "PLEASE SELECT A ROW FIRST !!!");
            return;
        }
        TableModel model = ProductTable.getModel();

        String ProductName = model.getValueAt(index, 0).toString();
        t1.setText(ProductName);

        String ProductQuantity = model.getValueAt(index, 1).toString();
        t2.setText(ProductQuantity);

        String ProductPrice = model.getValueAt(index, 2).toString();
        t3.setText(ProductPrice);

        String ProductDescription = model.getValueAt(index, 3).toString();
        t4.setText(ProductDescription);

        String ProductCategoryName = model.getValueAt(index, 4).toString();
        cb1.setSelectedItem(ProductCategoryName);

        b1.setEnabled(false);
        b2.setEnabled(true);
    }

    public void updateButton() {
        int selectedRow = ProductTable.getSelectedRow();
        if (selectedRow == -1) {
            return;
        }
        String Product_Name = t1.getText();
        String Product_Quantity = t2.getText();
        String Product_Price = t3.getText();
        String Product_Description = t4.getText();
        String Product_Category = (String) cb1.getSelectedItem();

        String url = "jdbc:mysql://localhost:3306/scm_java_project";
        String username = "root";
        String password = "";

        String query = "UPDATE manage_product SET Name=?,Quantity=?, Price=?, Description=?  WHERE  CategoryName=?";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection(url, username, password);
            PreparedStatement ps = c.prepareStatement(query);
            ps.setString(1, Product_Name);
            ps.setString(2, Product_Quantity);
            ps.setString(3, Product_Price);
            ps.setString(4, Product_Description);
            ps.setString(5, Product_Category);

            int rowsUpdated = ps.executeUpdate();
            ps.close();
            c.close();

            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(this, "DATA UPDATED SUCCESSFULLY !!");
                LoadProductData();
                resetButton();
            } else {
                JOptionPane.showMessageDialog(this, "UPDATED FAILED :CATEGORY NOT FOUND !!");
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
        cb1.setSelectedIndex(0);

        b1.setEnabled(true);
        b2.setEnabled(true);
    }
}
