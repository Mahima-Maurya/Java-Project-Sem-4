package Home_Page;

import Login_Page.SCMLoginPage;
import Manage_Category.ManageCategoryDatabase;
import Manage_Customer.ManageCustomerDatabase;
import Manage_Employee.ManageEmployeeDatabase;
import manage_product.ManageProductDatabase;
import Manage_Order.ManageOrderDatabase;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import static java.lang.System.exit;
import javax.swing.border.LineBorder;

public class HomePage extends JFrame implements ActionListener {

    JButton b1, b2, b3, b4, b5, b6;

    public HomePage() {
        setTitle("HOMEPAGE");
        setLayout(new BorderLayout()); // Use BorderLayout

        // Create a panel for buttons and set left-aligned FlowLayout
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 40, 50)); // Spacing: 20px between buttons

        // Initialize buttons
        b1 = new JButton("MANAGE EMPLOYEE");
        b2 = new JButton("MANAGE CATEGORY");
        b3 = new JButton("MANAGE PRODUCT");
        b4 = new JButton("MANAGE CUSTOMER");
        b5 = new JButton("MANAGE ORDER");
        b6 = new JButton("LOGOUT");

        // Set font
        Font buttonFont = new Font("Arial", Font.BOLD, 15);

        b1.setFont(buttonFont);
        b2.setFont(buttonFont);
        b3.setFont(buttonFont);
        b4.setFont(buttonFont);
        b5.setFont(buttonFont);
        b6.setFont(buttonFont);

        b1.setBorder(new LineBorder(Color.BLACK, 3));
        b2.setBorder(new LineBorder(Color.BLACK, 3));
        b3.setBorder(new LineBorder(Color.BLACK, 3));
        b4.setBorder(new LineBorder(Color.BLACK, 3));
        b5.setBorder(new LineBorder(Color.BLACK, 3));
        b6.setBorder(new LineBorder(Color.BLACK, 3));

        b1.setPreferredSize(new Dimension(200, 50));
        b2.setPreferredSize(new Dimension(200, 50));
        b3.setPreferredSize(new Dimension(200, 50));
        b4.setPreferredSize(new Dimension(200, 50));
        b5.setPreferredSize(new Dimension(200, 50));
        b6.setPreferredSize(new Dimension(200, 50));

        // Add buttons to panel
        topPanel.add(b1);
        topPanel.add(b2);
        topPanel.add(b3);
        topPanel.add(b4);
        topPanel.add(b5);
        topPanel.add(b6);

        // Add panel to the frame at the top
        add(topPanel, BorderLayout.NORTH);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setSize(1000, 1000);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        setLocationRelativeTo(null);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == b1) {
            new ManageEmployeeDatabase();
        }
        if (ae.getSource() == b2) {
            new ManageCategoryDatabase();
        }
        if (ae.getSource() == b3) {
            new ManageProductDatabase();
        }
        if (ae.getSource() == b4) {
            new ManageCustomerDatabase();
        }
        if (ae.getSource() == b5) {
            new ManageOrderDatabase();
        }

        if (ae.getSource() == b6) {
            int a = JOptionPane.showConfirmDialog(null, "DO TOU WANT TO LOGOUT ?", "Select", JOptionPane.YES_NO_OPTION);
            if (a == 0) {
                setVisible(false);
                new SCMLoginPage().setVisible(true);
            }
        }
    }
}
