import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LoginPage extends JFrame {
    private JPasswordField passwordField;
    private Connection con;
    private String userRole;

    public LoginPage() {
        setTitle("Login Page");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        Connect();
        
        // Main Panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Password Field
        JLabel passwordLabel = new JLabel("Enter Password:");
        passwordField = new JPasswordField(20);
        passwordField.setEchoChar('•'); // Hide password input
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(passwordLabel, gbc);
        
        gbc.gridy = 1;
        panel.add(passwordField, gbc);
        
        // Buttons
        JButton studentLogin = new JButton("Student Login");
        JButton librarianLogin = new JButton("Librarian Login");
        JButton adminLogin = new JButton("Admin Login");
        
        Dimension buttonSize = new Dimension(200, 40);
        studentLogin.setPreferredSize(buttonSize);
        librarianLogin.setPreferredSize(buttonSize);
        adminLogin.setPreferredSize(buttonSize);
        
        gbc.gridwidth = 1;
        gbc.gridy = 2;
        gbc.gridx = 0;
        panel.add(studentLogin, gbc);
        
        gbc.gridx = 1;
        panel.add(librarianLogin, gbc);
        
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        panel.add(adminLogin, gbc);
        
        // Action Listeners
        ActionListener loginListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String password = new String(passwordField.getPassword()); // Convert char[] to String
                userRole = e.getActionCommand();
                if (isValidPassword(userRole, password)) {
                    MainJFrame mainFrame = new MainJFrame(userRole);
                    mainFrame.setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Credentials", "Error", JOptionPane.ERROR_MESSAGE);
                }
                passwordField.setText(""); // Clear password field after authentication attempt
            }
        };
        
        studentLogin.addActionListener(loginListener);
        librarianLogin.addActionListener(loginListener);
        adminLogin.addActionListener(loginListener);
        
        studentLogin.setActionCommand("student");
        librarianLogin.setActionCommand("librarian");
        adminLogin.setActionCommand("admin");
        
        add(panel);
        setVisible(true);
    }
    
    public void Connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost/librarydb", "root", "NAFIZA1234anjum");
            if (con != null) {
                System.out.println("Connection established successfully.");
            }
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(LoginPage.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    private boolean isValidPassword(String role, String password) {
        if (role.equals("admin") && password.equals("superAdmin")) {
            return true;
        }
        
        try {
            String query = role.equals("student") ? "SELECT * FROM student WHERE studentid = ?" : "SELECT * FROM librarian WHERE lid = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, password);
            ResultSet rs = pst.executeQuery();
            return rs.next();
        } catch (SQLException ex) {
            Logger.getLogger(LoginPage.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
    
    public static void main(String[] args) {
        new LoginPage();
    }
}
