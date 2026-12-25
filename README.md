# Seminar Library Management System

A Java Swing-based desktop application designed to digitize 
and simplify seminar library operations. The system integrates 
a MySQL database with a role-based graphical user interface 
for students, librarians, and administrators.

Developed as an undergraduate Computer Science and
Engineering academic project.

## Features

### Student
- Search books by title, author, or genre.
- Check book availability.
- Book available books for future borrowing.
- View bookings and expiration times.

### Librarian
- Add, update, and remove book records.
- Manage student records.
- Manage book borrowing and returns.
- Track due dates and overdue fines.
- Search and book books on behalf of students.

### Administrator
- Manage student and librarian accounts.
- Manage book and borrowing records.
- Access administrative functionalities.

## Technologies Used

| Technology | Purpose |
|------------|---------|
| Java | Application development |
| Java Swing | Graphical user interface |
| MySQL | Database management |
| JDBC | Database connectivity |
| Apache NetBeans | Development environment |
| Apache Ant | Project build management |

## System Architecture

The application consists of three main components:

- **Presentation Layer:** Java Swing interfaces for user
  interaction and navigation.
- **Application Layer:** Business logic for authentication,
  user management, borrowing, booking, and searching.
- **Database Layer:** MySQL database for storing and
  managing library records.

## Database Structure

The system uses the following database tables:

- Student
- Librarian
- Book
- Borrow
- Booking

## Application Modules

| Module | Functionality |
|--------|---------------|
| LoginPage | Role-based user authentication |
| MainJFrame | Role-based dashboard and navigation |
| StudentJFrame | Student record management |
| BookJFrame | Book inventory management |
| BorrowJFrame | Borrowing, returns, and fine tracking |
| SearchPage | Book searching and availability checking |
| BookingPage | Book reservation management |
| LibrarianJFrame | Librarian account management |

## Getting Started

### Prerequisites

- Java Development Kit (JDK)
- Apache NetBeans IDE
- MySQL Server
- MySQL Connector/J (JDBC driver)

### Installation

1. Clone the repository:

   git clone https://github.com/NafizaAnjum/library-management-system.git

2. Open the project in Apache NetBeans.
3. Set up the MySQL database and required tables.
4. Configure the database connection in the Java source code
   using your local MySQL credentials.
5. Add the MySQL JDBC driver to the project dependencies.
6. Build and run the application.

## Testing

The project followed a structured development process,
including:

- Requirement gathering and analysis
- System and database design
- Application development
- Unit testing
- Integration testing
- User acceptance testing

## Learning Outcomes

Through this project, I gained practical experience in:

- Object-oriented programming in Java
- Desktop GUI development using Java Swing
- Relational database design
- Database connectivity using JDBC
- CRUD operations
- Role-based access control
- Application development and testing

## Acknowledgements

Part of the initial implementation was developed with
guidance from the following YouTube tutorial:

[Original Tutorial](https://www.youtube.com/watch?v=NqyN6KHe8jo)

The tutorial served as a foundation for part of the
project, which was subsequently modified, extended,
and customized to address seminar library management
requirements.

Third-party icons belong to their respective
creators and remain subject to their original licenses.

## Contributor

**Nafiza Anjum**
**Umma Lutfia Afroze**
