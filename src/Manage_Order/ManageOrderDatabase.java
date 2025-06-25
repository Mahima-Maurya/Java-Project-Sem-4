package Manage_Order;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.*;
import java.sql.Statement;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public class ManageOrderDatabase extends JFrame implements ActionListener {

    JLabel l1, l2;
    JTextField t1, t2, t3, t4, t5, t6, t7, t8, t9;
    JButton Reset, Close, AddTocart, SaveOrderDetails;
    JTable CustomerTable, ProductTable, OrderTable;
    DefaultTableModel CustomerTableModel, ProductTableModel, OrderTableModel;
    JPanel CustomerTablePanel, CustomerFormPanel, ProductTablePanel, ProductFormPanel, OrderTablePanel, OrderFormPanel;

    public ManageOrderDatabase() {

        setTitle("MANAGE ORDER");
        setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel(new GridLayout(1, 3, 10, 10));

        JPanel CustomerListPanel = new JPanel(new BorderLayout());
        CustomerListPanel.setBorder(BorderFactory.createTitledBorder("CUSTOMER LIST PANEL"));
        JPanel ProductListPanel = new JPanel();
        ProductListPanel.setBorder(BorderFactory.createTitledBorder("PRODUCT LIST PANEL"));
        JPanel OrderListPanel = new JPanel();
        OrderListPanel.setBorder(BorderFactory.createTitledBorder("ORDER LIST PANEL"));

        //CUSTOMER TABLE PANEL
        CustomerTablePanel = new JPanel(new BorderLayout());
        CustomerTableModel = new DefaultTableModel(new String[]{"CUSTOMER NAME", "MOBILE NUMBER", "EMAIL", "CITY"}, 0);
        CustomerTable = new JTable(CustomerTableModel);
        JScrollPane CustomerTableScroll = new JScrollPane(CustomerTable);

        CustomerTable.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int index = CustomerTable.getSelectedRow();
                if (index != -1) {
                    String name = CustomerTableModel.getValueAt(index, 0).toString();
                    t1.setText(name);
                    String mob_no = CustomerTableModel.getValueAt(index, 1).toString();
                    t2.setText(mob_no);
                    String email = CustomerTableModel.getValueAt(index, 2).toString();
                    t3.setText(email);
                    String address = CustomerTableModel.getValueAt(index, 3).toString();
                    t4.setText(address);
                }
            }
        });
        //PRODUCT TABLE PANEL
        ProductTablePanel = new JPanel(new BorderLayout());
        ProductTableModel = new DefaultTableModel(new String[]{"ID", "NAME", "QUANTITY", "PRICE", "DESCRIPTION", "CATEGORY NAME"}, 0);
        ProductTable = new JTable(ProductTableModel);
        JScrollPane ProductTableScroll = new JScrollPane(ProductTable);

        ProductTable.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int selectedRow = ProductTable.getSelectedRow();
                if (selectedRow != -1) {
                    t5.setText(ProductTableModel.getValueAt(selectedRow, 1).toString());// Name
                    t7.setText(ProductTableModel.getValueAt(selectedRow, 3).toString()); // PRICE
                    t8.setText(ProductTableModel.getValueAt(selectedRow, 4).toString()); // DESCRIPTION
                    t9.setText(ProductTableModel.getValueAt(selectedRow, 5).toString()); // CATEGORY

                    t6.setText("");
                }
            }
        });

        //CUSTOMER TABLE PANEL
        OrderTablePanel = new JPanel(new BorderLayout());
        OrderTableModel = new DefaultTableModel(new String[]{"PRODUCT ID ", "NAME", "QUANTITY", "PRICE", "DESCRIPTION", "SUB TOTAL"}, 0);
        OrderTable = new JTable(OrderTableModel);
        JScrollPane OrderTableScroll = new JScrollPane(OrderTable);

        // Adding components to the ProductTablePanel
        CustomerTablePanel.add(CustomerTableScroll, BorderLayout.CENTER);
        // Adding components to the ProductTablePanel
        ProductTablePanel.add(ProductTableScroll, BorderLayout.CENTER);
        // Adding components to the ProductTablePanel
        OrderTablePanel.add(OrderTableScroll, BorderLayout.CENTER);

        // Right Panel: CUSTOMER FORM
        CustomerFormPanel = new JPanel(new GridBagLayout());
        CustomerFormPanel.setBorder(new LineBorder(Color.BLACK, 3));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.EAST;

        // Right Panel: CUSTOMER FORM
        ProductFormPanel = new JPanel(new GridBagLayout());
        ProductFormPanel.setBorder(new LineBorder(Color.BLACK, 3));
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.EAST;

        OrderFormPanel = new JPanel(new GridBagLayout());
        OrderFormPanel.setBorder(new LineBorder(Color.BLACK, 3));
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.EAST;

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, CustomerTablePanel, CustomerFormPanel);
        splitPane.setDividerLocation(300);
        CustomerListPanel.add(splitPane, BorderLayout.CENTER);
        JSplitPane ProductSplitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, ProductTablePanel, ProductFormPanel);
        ProductSplitPane.setDividerLocation(300);
        ProductListPanel.add(ProductSplitPane, BorderLayout.CENTER);
        JSplitPane OrderSplitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, OrderTablePanel, OrderFormPanel);
        OrderSplitPane.setDividerLocation(350);
        OrderListPanel.add(OrderSplitPane, BorderLayout.CENTER);

        //Customer Form
        l1 = new JLabel("SELECTED CUSTOMER");
        l1.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        CustomerFormPanel.add(l1, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        CustomerFormPanel.add(new JLabel("NAME"), gbc);
        t1 = new JTextField(20);
        gbc.gridx = 1;
        CustomerFormPanel.add(t1, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        CustomerFormPanel.add(new JLabel("MOBILE NUMBER"), gbc);
        t2 = new JTextField(20);
        gbc.gridx = 1;
        CustomerFormPanel.add(t2, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        CustomerFormPanel.add(new JLabel("EMAIL ID"), gbc);
        t3 = new JTextField(20);
        gbc.gridx = 1;
        CustomerFormPanel.add(t3, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        CustomerFormPanel.add(new JLabel("CITY"), gbc);
        t4 = new JTextField(20);
        gbc.gridx = 1;
        CustomerFormPanel.add(t4, gbc);

        //Product Form
        l2 = new JLabel("SELECTED PRODUCT");
        l2.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        ProductFormPanel.add(l2, gbc);

        // CUSTOMER NAME
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        ProductFormPanel.add(new JLabel("NAME"), gbc);
        t5 = new JTextField(20);
        gbc.gridx = 1;
        ProductFormPanel.add(t5, gbc);

        // CUSTOMER MOBILE NUMBER
        gbc.gridx = 0;
        gbc.gridy = 2;
        ProductFormPanel.add(new JLabel("QUANTITY"), gbc);
        t6 = new JTextField(20);
        gbc.gridx = 1;
        ProductFormPanel.add(t6, gbc);

        // CUSTOMER EMAIL ID
        gbc.gridx = 0;
        gbc.gridy = 3;
        ProductFormPanel.add(new JLabel("PRICE"), gbc);
        t7 = new JTextField(20);
        gbc.gridx = 1;
        ProductFormPanel.add(t7, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        ProductFormPanel.add(new JLabel("DESCRIPTION"), gbc);
        t8 = new JTextField(20);
        gbc.gridx = 1;
        ProductFormPanel.add(t8, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        ProductFormPanel.add(new JLabel("CATEGORY NAME"), gbc);
        t9 = new JTextField(20);
        gbc.gridx = 1;
        ProductFormPanel.add(t9, gbc);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        AddTocart = new JButton("ADD TO CART");
        AddTocart.addActionListener(this);
        ProductFormPanel.add(AddTocart, gbc);

        //Order Buttons
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        SaveOrderDetails = new JButton("SAVE ORDER DETAILS");
        SaveOrderDetails.addActionListener(this);
        OrderFormPanel.add(SaveOrderDetails, gbc);

        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        Reset = new JButton("RESET");
        Reset.addActionListener(this);
        OrderFormPanel.add(Reset, gbc);

        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        Close = new JButton("Close");
        Close.addActionListener(this);
        OrderFormPanel.add(Close, gbc);

        mainPanel.add(CustomerListPanel);
        mainPanel.add(ProductListPanel);
        mainPanel.add(OrderListPanel);

        add(mainPanel, BorderLayout.CENTER);

        loadCustomerData();
        loadProductData();

        
        setVisible(true);
        setSize(1400, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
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

    public void loadProductData() {
        String url = "jdbc:mysql://localhost:3306/scm_java_project";
        String username = "root";
        String password = "";

        String query = "SELECT ProductId,Name, Quantity, Price, Description, CategoryName FROM manage_product";
        ProductTableModel.setRowCount(0);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection(url, username, password);
            Statement st = c.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                String ProductId = rs.getString("ProductId");
                String ProductName = rs.getString("Name");
                String ProductQuantity = rs.getString("Quantity");
                String ProductPrice = rs.getString("Price");
                String ProductDescription = rs.getString("Description");
                String ProductCategoryName = rs.getString("CategoryName");

                ProductTableModel.addRow(new Object[]{ProductId, ProductName, ProductQuantity, ProductPrice, ProductDescription, ProductCategoryName});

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

    public void actionPerformed(ActionEvent ae) {

        String url = "jdbc:mysql://localhost:3306/scm_java_project";
        String username = "root";
        String password = "";

        if (ae.getSource() == Reset) {
            resetButton();
        }
        if (ae.getSource() == Close) {
            setVisible(false);
        }
        if (ae.getSource() == AddTocart) {
            int index = ProductTable.getSelectedRow();
            if (index == -1) {
                JOptionPane.showMessageDialog(this, "PLEASE SELECT PRODUCT DETAILS FIRST !!!");
                return;
            }

            String NumberOfUnits = t6.getText();
            String id = ProductTableModel.getValueAt(index, 0).toString();

            String query = "SELECT * FROM manage_product WHERE ProductId=?";
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection c = DriverManager.getConnection(url, username, password);
                PreparedStatement pst = c.prepareStatement(query);
                pst.setString(1, id);

                ResultSet rs = pst.executeQuery();
                while (rs.next()) {
                    if (rs.getInt("Quantity") >= Integer.parseInt(NumberOfUnits)) {
                        AddToCart();
                    } else {
                        JOptionPane.showMessageDialog(this, "PRODUCT IS OUT OF STOCK. ONLY " + rs.getInt("Quantity") + " LEFT");
                    }
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, e);
            }
        }
        if (ae.getSource() == SaveOrderDetails) {
            int orderIndex = OrderTable.getSelectedRow();
            if (orderIndex == -1) { 
                JOptionPane.showMessageDialog(this, "PLEASE SELECT AN ORDER FIRST !!!");
                return;
            }

            int customerIndex = CustomerTable.getSelectedRow();
            if (customerIndex == -1) {  
                JOptionPane.showMessageDialog(this, "PLEASE SELECT A CUSTOMER FIRST !!!");
                return;
            }

            String orderId = OrderTableModel.getValueAt(orderIndex, 0).toString();
            String totalPaid = OrderTableModel.getValueAt(orderIndex, 5).toString();
            String customerName = CustomerTableModel.getValueAt(customerIndex, 0).toString();
            String customerEmail = CustomerTableModel.getValueAt(customerIndex, 2).toString();

            try {
                SimpleDateFormat myFormat = new SimpleDateFormat("dd-MM-yyyy");
                Calendar cal = Calendar.getInstance();
                
                Connection c = DriverManager.getConnection(url, username, password);
                PreparedStatement ps = c.prepareStatement("INSERT INTO order_details(OrderId, CustomerName,Email, OrderDate, totalPaid) VALUES (?,?,?,?,?)");
                
                ps.setString(1, orderId);
                ps.setString(2, customerName);
                ps.setString(3, customerEmail);
                ps.setString(4, myFormat.format(cal.getTime()));
                ps.setString(5, totalPaid);
                ps.executeUpdate(); 
                
                JOptionPane.showMessageDialog(this, "ORDER DETAILS SAVED SUCCESSFULLY !!!");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, e);
            }
        }

    }

    public void AddToCart() {
        int index = ProductTable.getSelectedRow();
        String id = ProductTableModel.getValueAt(index, 0).toString();
        String name = t5.getText();
        String quantity = t6.getText();
        String price = t7.getText();
        String description = t8.getText();

        String url = "jdbc:mysql://localhost:3306/scm_java_project";
        String username = "root";
        String password = "";

        try {
            int totalPrice = Integer.parseInt(quantity) * Integer.parseInt(price);
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection(url, username, password);

            String checkQuery = "SELECT COUNT(*) FROM manage_order WHERE ProductId=?";
            PreparedStatement checkStmt = c.prepareStatement(checkQuery);
            checkStmt.setString(1, id);
            ResultSet rs = checkStmt.executeQuery();
            rs.next();

            if (rs.getInt(1) > 0) {
                JOptionPane.showMessageDialog(this, "PRODUCT ALREADY EXIST IN THE ORDER TABLE!!!");
            } else {
                
                String insertQuery = "INSERT INTO manage_order (ProductId, Name, Quantity, Price, Description, SubTotal) VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement ps = c.prepareStatement(insertQuery);
                ps.setString(1, id);
                ps.setString(2, name);
                ps.setString(3, quantity);
                ps.setString(4, price);
                ps.setString(5, description);
                ps.setInt(6, totalPrice);
                ps.executeUpdate();
                ps.close();

                JOptionPane.showMessageDialog(this, "PRODUCT ADDED TO CART SUCCESSFULLY!!!");
                LoadOrderData(); 
            }

            checkStmt.close();
            c.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }

        resetButton();
    }

    public void LoadOrderData() {
        String url = "jdbc:mysql://localhost:3306/scm_java_project";
        String username = "root";
        String password = "";
        String query = "SELECT * FROM manage_order";

        OrderTableModel.setRowCount(0); // Clear existing rows

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection(url, username, password);
            Statement st = c.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {

                String id = rs.getString("ProductId");
                String name = rs.getString("Name");
                String quantity = rs.getString("Quantity");
                String price = rs.getString("Price");
                String description = rs.getString("Description");
                String subTotal = rs.getString("SubTotal");

                OrderTableModel.addRow(new Object[]{id, name, quantity, price, description, subTotal});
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

    public void resetButton() {
        t1.setText("");
        t2.setText("");
        t3.setText("");
        t4.setText("");
        t5.setText("");
        t6.setText("");
        t7.setText("");
        t8.setText("");
        t9.setText("");

        Reset.setEnabled(true);
    }
}
