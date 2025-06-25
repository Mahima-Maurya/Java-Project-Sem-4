package Login_Page;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.*;
import Home_Page.HomePage;
import static java.lang.System.exit;

public class SCMLoginPage extends JFrame implements ActionListener {

    JLabel l1, l2, l3, l4;
    JTextField jtuserName;
    JPasswordField jPassword;
    JCheckBox show_password;
    JButton bExit, bLogin;

    public SCMLoginPage() {
        setTitle("LOGIN PAGE");
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Creating panel with border
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new LineBorder(Color.BLACK, 3)); // Adding border
     

        // WELCOME Label
        l1 = new JLabel("WELCOME!!!");
        l1.setFont(new Font("Arial", Font.BOLD, 22));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(l1, gbc);

        // Sub-heading
        l4 = new JLabel("LOG INTO YOUR ACCOUNT");
        l4.setFont(new Font("Arial", Font.BOLD, 18));
        gbc.gridy = 1;
        formPanel.add(l4, gbc);

        // Username Label
        l2 = new JLabel("USERNAME: ");
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(l2, gbc);

        // Username Field
        jtuserName = new JTextField(20);
        gbc.gridx = 1;
        formPanel.add(jtuserName, gbc);

        // Password Label
        l3 = new JLabel("PASSWORD: ");
        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(l3, gbc);

        // Password Field
        jPassword = new JPasswordField(20);
        gbc.gridx = 1;
        formPanel.add(jPassword, gbc);

        // Show Password Checkbox
        show_password = new JCheckBox("SHOW PASSWORD");
        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(show_password, gbc);
        show_password.addActionListener(this);

        // Buttons Panel for alignment
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        bExit = new JButton("EXIT");
        bLogin = new JButton("LOGIN");

        bExit.addActionListener(this);
        bLogin.addActionListener(this);
        
        
        buttonPanel.add(bExit);
        buttonPanel.add(bLogin);
        
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(buttonPanel, gbc);
        
        // Add the form panel to the frame
        add(formPanel);

        // Window Settings
        setSize(893, 700);
        setLocationRelativeTo(null); // Center window
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == bLogin) {
            if (jtuserName.getText().equals("")) {
                JOptionPane.showMessageDialog(this, "PLEASE FILL OUT YOUR USERNAME");
            } else if (new String(jPassword.getPassword()).equals("")) { // Proper way to get password text
                JOptionPane.showMessageDialog(this, "PLEASE FILL OUT YOUR PASSWORD");
            } else if (jtuserName.getText().equals("Admin") && new String(jPassword.getPassword()).equals("SCM123")) {
                JOptionPane.showMessageDialog(this, "LOGIN SUCCESSFUL!!!");
                new HomePage();
            } else {
                JOptionPane.showMessageDialog(this, "WRONG USERNAME OR PASSWORD !!!", "Message", JOptionPane.ERROR_MESSAGE);
            }  
        }
        
        if(show_password.isSelected()){
            jPassword.setEchoChar((char)0);
        }else{
            jPassword.setEchoChar('*');
        }
        
        if(ae.getSource()== bExit){
            int a=JOptionPane.showConfirmDialog(null,"DO TOU WANT TO EXIT THE APPLICATION ?","Select",JOptionPane.YES_NO_OPTION);
            if(a==0){
                System.exit(0);
            }
        }
    }
}
