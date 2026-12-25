import javax.swing.JOptionPane;


public class MainJFrame extends javax.swing.JFrame {

    private String userRole;

    public MainJFrame(String role) {
        this.userRole = role;
        initComponents();
        setExtendedState(MainJFrame.MAXIMIZED_BOTH);
        applyRoleRestrictions();
    }

    private void applyRoleRestrictions() {
    // If the user is a student, only allow access to the Search button
    if (userRole.equals("student")) {
        student.setEnabled(false); // Disable Student Management
        book.setEnabled(false); // Disable Book Management
        borrow.setEnabled(false); // Disable Borrowing
        librarian.setEnabled(false); // Disable Librarian Management
    } 
    // If the user is a librarian, restrict the Librarian feature
    else if (userRole.equals("librarian")) {
        librarian.setEnabled(false); // Disable Librarian Management (Corrected)
    } 
}// If admin, no restrictions (everything remains enabled)
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jButton5 = new javax.swing.JButton();
        student = new javax.swing.JButton();
        book = new javax.swing.JButton();
        borrow = new javax.swing.JButton();
        librarian = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        Search = new javax.swing.JButton();
        Booking = new javax.swing.JButton();
        Logout = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(204, 204, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("SEMINAR LIBRARY MANAGEMENT SYSTEM");

        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jButton5.setText("X");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 969, Short.MAX_VALUE)
                .addComponent(jButton5)
                .addGap(20, 20, 20))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton5)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1540, -1));

        student.setBackground(new java.awt.Color(204, 204, 255));
        student.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        student.setText("Student");
        student.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                studentActionPerformed(evt);
            }
        });
        getContentPane().add(student, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 110, 310, -1));

        book.setBackground(new java.awt.Color(204, 204, 255));
        book.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        book.setText("Book");
        book.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bookActionPerformed(evt);
            }
        });
        getContentPane().add(book, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 170, 310, -1));

        borrow.setBackground(new java.awt.Color(204, 204, 255));
        borrow.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        borrow.setText("Borrowing");
        borrow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                borrowActionPerformed(evt);
            }
        });
        getContentPane().add(borrow, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 230, 310, -1));

        librarian.setBackground(new java.awt.Color(204, 204, 255));
        librarian.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        librarian.setText("Librarian");
        librarian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                librarianActionPerformed(evt);
            }
        });
        getContentPane().add(librarian, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 290, 310, -1));
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 270, -1, -1));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/1_6Jp3vJWe7VFlFHZ9WhSJng.jpg"))); // NOI18N
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 80, 1140, 700));

        Search.setBackground(new java.awt.Color(204, 204, 255));
        Search.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Search.setText("Search");
        Search.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SearchActionPerformed(evt);
            }
        });
        getContentPane().add(Search, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 350, 310, 30));

        Booking.setBackground(new java.awt.Color(204, 204, 255));
        Booking.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Booking.setText("Booking");
        Booking.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BookingActionPerformed(evt);
            }
        });
        getContentPane().add(Booking, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 410, 310, 30));

        Logout.setBackground(new java.awt.Color(204, 204, 255));
        Logout.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Logout.setText("LogOut");
        Logout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LogoutActionPerformed(evt);
            }
        });
        getContentPane().add(Logout, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 563, 110, 40));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
              dispose();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void studentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_studentActionPerformed
        new StudentJFrame().setVisible(true);
    }//GEN-LAST:event_studentActionPerformed

    private void bookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bookActionPerformed
        new BookJFrame().setVisible(true);
    }//GEN-LAST:event_bookActionPerformed

    private void borrowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_borrowActionPerformed
        new BorrowJFrame().setVisible(true);
    }//GEN-LAST:event_borrowActionPerformed

    private void librarianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_librarianActionPerformed
        new LibrarianJFrame().setVisible(true);
    }//GEN-LAST:event_librarianActionPerformed

    private void SearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchActionPerformed
        new SearchPage().setVisible(true);
    }//GEN-LAST:event_SearchActionPerformed

    private void BookingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BookingActionPerformed
        new BookingPage().setVisible(true);
    }//GEN-LAST:event_BookingActionPerformed

    private void LogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LogoutActionPerformed
        int choice = JOptionPane.showConfirmDialog(
        this,
        "Are you sure you want to logout?",
        "Logout Confirmation",
        JOptionPane.YES_NO_OPTION
    );

    if (choice == JOptionPane.YES_OPTION) {
        // Close all other frames except the login page
        dispose(); // Close the MainJFrame

        // Open the LoginPage (ensure only one instance is visible)
        LoginPage loginPage = new LoginPage();
        loginPage.setVisible(true);
        
        // Close other windows that might be open
        for (java.awt.Window window : java.awt.Window.getWindows()) {
            if (window != loginPage) {
                window.dispose(); // Close all non-login frames
            }
        }
    }// TODO add your handling code here:
    }//GEN-LAST:event_LogoutActionPerformed


    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainJFrame("admin").setVisible(true); // Defaulting to admin for testing
            }
        });
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Booking;
    private javax.swing.JButton Logout;
    private javax.swing.JButton Search;
    private javax.swing.JButton book;
    private javax.swing.JButton borrow;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JButton librarian;
    private javax.swing.JButton student;
    // End of variables declaration//GEN-END:variables
}
