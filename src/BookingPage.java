import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class BookingPage extends JFrame {
    private JTextField studentIdField, bookIdField;
    private JButton bookButton, deleteButton;
    private JTable bookingTable;
    private DefaultTableModel tableModel;
    private ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

    public BookingPage() {
        setTitle("Booking");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel titlePanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("Booking", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        

        titlePanel.add(titleLabel, BorderLayout.CENTER);
       

        // Add a vertical gap after the title
        JPanel gapPanel = new JPanel();
        gapPanel.setPreferredSize(new Dimension(0, 20)); // 20px gap
        titlePanel.add(gapPanel, BorderLayout.SOUTH);

        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        JLabel studentIdLabel = new JLabel("Student ID:");
        studentIdLabel.setFont(new Font("Arial", Font.BOLD, 14));
        inputPanel.add(studentIdLabel);
        studentIdField = new JTextField();
        inputPanel.add(studentIdField);

        JLabel bookIdLabel = new JLabel("Book ID:");
        bookIdLabel.setFont(new Font("Arial", Font.BOLD, 14));
        inputPanel.add(bookIdLabel);
        bookIdField = new JTextField();
        inputPanel.add(bookIdField);

        bookButton = new JButton("Book");
        inputPanel.add(bookButton);
        deleteButton = new JButton("Delete");
        inputPanel.add(deleteButton);

        tableModel = new DefaultTableModel(new String[]{"Student ID", "Book ID", "Book Title", "Booking Time", "Expiration Time"}, 0);
        bookingTable = new JTable(tableModel);

        add(titlePanel, BorderLayout.NORTH);
        add(inputPanel, BorderLayout.CENTER);
        add(new JScrollPane(bookingTable), BorderLayout.SOUTH);

        bookButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bookBook();
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteBooking();
            }
        });

        loadBookings();
    }

    private void loadBookings() {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/librarydb", "root", "NAFIZA1234anjum")) {
            String query = "SELECT b.studentid, b.bookid, bk.bookname, b.booking_time, b.expiration_time FROM booking b JOIN book bk ON b.bookid = bk.bookid";
            try (PreparedStatement pstmt = conn.prepareStatement(query); ResultSet rs = pstmt.executeQuery()) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                while (rs.next()) {
                    tableModel.addRow(new Object[]{rs.getString("studentid"), rs.getString("bookid"), rs.getString("bookname"), sdf.format(rs.getTimestamp("booking_time")), sdf.format(rs.getTimestamp("expiration_time"))});
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

   private void bookBook() {
    String studentId = studentIdField.getText().trim();
    String bookId = bookIdField.getText().trim();

    if (studentId.isEmpty() || bookId.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter both Student ID and Book ID", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/librarydb", "root", "NAFIZA1234anjum")) {
        String bookTitle = getBookTitle(conn, bookId);
        if (bookTitle == null) {
            JOptionPane.showMessageDialog(this, "Invalid Book ID", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Check if the book is available
        String checkStatusQuery = "SELECT status FROM book WHERE bookid = ?";
        try (PreparedStatement checkStmt = conn.prepareStatement(checkStatusQuery)) {
            checkStmt.setString(1, bookId);
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next()) {
                String status = rs.getString("status");
                System.out.println("Book Status: " + status); // Log the status for debugging
                if (!status.equals("available")) {
                    JOptionPane.showMessageDialog(this, "Book is already borrowed or booked!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } else {
                JOptionPane.showMessageDialog(this, "Book not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        // If available, proceed with booking the book
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Timestamp bookingTime = new Timestamp(System.currentTimeMillis());
        long expirationMillis = 20000; // 20 seconds for testing
        Timestamp expirationTime = new Timestamp(bookingTime.getTime() + expirationMillis);

        conn.setAutoCommit(false); // Start transaction

        // Insert booking into database
        String insertQuery = "INSERT INTO booking (studentid, bookid, booking_time, expiration_time) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(insertQuery)) {
            pstmt.setString(1, studentId);
            pstmt.setString(2, bookId);
            pstmt.setTimestamp(3, bookingTime);
            pstmt.setTimestamp(4, expirationTime);
            pstmt.executeUpdate();
        }

        // Update book status to "booked"
        String updateBookQuery = "UPDATE book SET status = 'booked' WHERE bookid = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(updateBookQuery)) {
            pstmt.setString(1, bookId);
            pstmt.executeUpdate();
        }

        conn.commit(); // Commit transaction

        tableModel.addRow(new Object[]{studentId, bookId, bookTitle, sdf.format(bookingTime), sdf.format(expirationTime)});
        JOptionPane.showMessageDialog(this, "Book booked successfully!");

        studentIdField.setText("");
        bookIdField.setText("");

        // Schedule auto-deletion after expiration time
        scheduler.schedule(() -> expireBooking(bookId), expirationMillis, TimeUnit.MILLISECONDS);
    } catch (SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}

    // Auto-delete function
    private void expireBooking(String bookId) {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/librarydb", "root", "NAFIZA1234anjum")) {
            conn.setAutoCommit(false); // Start transaction

            // Delete the expired booking
            String deleteQuery = "DELETE FROM booking WHERE bookid = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(deleteQuery)) {
                pstmt.setString(1, bookId);
                pstmt.executeUpdate();
            }

            // Set book status back to "available"
            String updateBookQuery = "UPDATE book SET status = 'available' WHERE bookid = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(updateBookQuery)) {
                pstmt.setString(1, bookId);
                pstmt.executeUpdate();
            }

            conn.commit(); // Commit transaction

            // Remove the booking from the UI table
            SwingUtilities.invokeLater(() -> {
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    if (tableModel.getValueAt(i, 1).equals(bookId)) {
                        tableModel.removeRow(i);
                        break;
                    }
                }
            });

            System.out.println("Booking for book ID " + bookId + " expired, deleted, and book marked as Available.");
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void deleteBooking() {
        int selectedRow = bookingTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a booking to delete", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String studentId = (String) tableModel.getValueAt(selectedRow, 0);
        String bookId = (String) tableModel.getValueAt(selectedRow, 1);

        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/librarydb", "root", "NAFIZA1234anjum")) {
            conn.setAutoCommit(false); // Start transaction

            // Delete booking from database
            String deleteQuery = "DELETE FROM booking WHERE studentid = ? AND bookid = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(deleteQuery)) {
                pstmt.setString(1, studentId);
                pstmt.setString(2, bookId);
                pstmt.executeUpdate();
            }

            // Set book status back to "available"
            String updateBookQuery = "UPDATE book SET status = 'available' WHERE bookid = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(updateBookQuery)) {
                pstmt.setString(1, bookId);
                pstmt.executeUpdate();
            }

            conn.commit(); // Commit transaction

            tableModel.removeRow(selectedRow);
            JOptionPane.showMessageDialog(this, "Booking deleted successfully!");
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String getBookTitle(Connection conn, String bookId) throws SQLException {
        String query = "SELECT bookname FROM book WHERE bookid = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, bookId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getString("bookname");
            }
        }
        return null;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BookingPage().setVisible(true));
    }
}
