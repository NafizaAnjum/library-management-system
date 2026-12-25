import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.*;

public class SearchPage extends JFrame {
    private JTextField searchField;
    private JButton searchButton;
    private JTable bookTable;
    private DefaultTableModel tableModel;
    private JButton availableButton, borrowedButton, bookedButton, allBooksButton;

    public SearchPage() {
        setTitle("Book Search Page");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new BorderLayout());
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 10));

        availableButton = new JButton("Available");
        borrowedButton = new JButton("Borrowed");
        bookedButton = new JButton("Booked");
        allBooksButton = new JButton("All Books");
        searchField = new JTextField(30);
        searchButton = new JButton("Search");

        availableButton.setPreferredSize(new Dimension(120, 40));
        borrowedButton.setPreferredSize(new Dimension(120, 40));
        bookedButton.setPreferredSize(new Dimension(120, 40));
        allBooksButton.setPreferredSize(new Dimension(120, 40));
        searchButton.setPreferredSize(new Dimension(120, 40));

        filterPanel.add(availableButton);
        filterPanel.add(borrowedButton);
        filterPanel.add(bookedButton);
        filterPanel.add(allBooksButton);

        searchPanel.add(new JLabel("Search Book: "));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        topPanel.add(filterPanel, BorderLayout.WEST);
        topPanel.add(searchPanel, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // Updated table model with new column
        tableModel = new DefaultTableModel(
            new String[]{"Book ID", "Title", "Author", "Publisher", "Availability", "Return Date"}, 0);
        bookTable = new JTable(tableModel);
        bookTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane scrollPane = new JScrollPane(bookTable);
        add(scrollPane, BorderLayout.CENTER);

        searchButton.addActionListener(this::searchBooks);
        availableButton.addActionListener(e -> filterBooks("available"));
        borrowedButton.addActionListener(e -> filterBooks("borrowed"));
        bookedButton.addActionListener(e -> filterBooks("booked"));
        allBooksButton.addActionListener(e -> filterBooks("all"));
    }

    private void searchBooks(ActionEvent e) {
        tableModel.setRowCount(0);
        String query = searchField.getText().trim();
        if (query.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a search term.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String sql = "SELECT bookid, bookname, author, publisher, status AS availability, date_return " +
                     "FROM book LEFT JOIN borrow ON book.bookid = borrow.bid " +
                     "WHERE (bookid LIKE ? OR bookname LIKE ? OR author LIKE ? OR publisher LIKE ?)";

        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/librarydb", "root", "NAFIZA1234anjum");
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            for (int i = 1; i <= 4; i++) {
                stmt.setString(i, "%" + query + "%");
            }

            try (ResultSet rs = stmt.executeQuery()) {
                if (!rs.isBeforeFirst()) {
                    JOptionPane.showMessageDialog(this, "No books found.", "Search Results", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    while (rs.next()) {
                        tableModel.addRow(new Object[]{
                                rs.getInt("bookid"),
                                rs.getString("bookname"),
                                rs.getString("author"),
                                rs.getString("publisher"),
                                rs.getString("availability"),
                                rs.getDate("date_return") != null ? rs.getDate("date_return").toString() : "N/A"
                        });
                    }
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void filterBooks(String filterType) {
        tableModel.setRowCount(0);
        String sql = "SELECT bookid, bookname, author, publisher, status AS availability, date_return FROM book " +
                     "LEFT JOIN borrow ON book.bookid = borrow.bid";
        if (filterType.equals("available")) {
            sql += " WHERE status = 'available'";
        } else if (filterType.equals("borrowed")) {
            sql += " WHERE status = 'borrowed'";
        } else if (filterType.equals("booked")) {
            sql += " WHERE status = 'booked'";
        }

        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/librarydb", "root", "NAFIZA1234anjum");
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            try (ResultSet rs = stmt.executeQuery()) {
                if (!rs.isBeforeFirst()) {
                    JOptionPane.showMessageDialog(this, "No books found.", "Filter Results", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    while (rs.next()) {
                        tableModel.addRow(new Object[]{
                                rs.getInt("bookid"),
                                rs.getString("bookname"),
                                rs.getString("author"),
                                rs.getString("publisher"),
                                rs.getString("availability"),
                                rs.getDate("date_return") != null ? rs.getDate("date_return").toString() : "N/A"
                        });
                    }
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SearchPage().setVisible(true));
    }
}
