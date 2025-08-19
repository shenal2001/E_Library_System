# E-Library System (Java)

This is a Java-based E-Library System designed to manage digital library resources, users, and transactions. The system facilitates book management, user registration, borrowing and returning books, and administrative functionalities, providing a comprehensive platform for library automation.

## Features

- **User Management**: Register, login, and manage library users (students, faculty, and admins).
- **Book Management**: Add, update, delete, and search for books in the library.
- **Borrowing System**: Borrow and return books with due date tracking and overdue notifications.
- **Administrative Controls**: Manage users, books, and transactions with admin privileges.
- **Search Functionality**: Search books by title, author, category, or ISBN.
- **Transaction History**: Track borrowing and returning history for all users.

## Technologies Used

- **Java** (Core Java, Swing/JavaFX for GUI, JDBC)
- **Database**: MySQL or SQLite (configurable)
- **Maven** (for dependency management)
- **IDE**: NetBeans, IntelliJ IDEA, or Eclipse

## Getting Started

### Prerequisites

- Java JDK 8 or higher
- Maven (optional, for dependency management)
- MySQL or SQLite database

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/raveenadhikari/E-Library-System-Java.git
   cd E-Library-System-Java
   ```

2. **Configure the database**
   - Set up your MySQL or SQLite database.
   - Update database connection settings in the configuration file (`dbconfig.properties` or similar).

3. **Build and Run**
   - With Maven:
     ```bash
     mvn clean install
     mvn exec:java
     ```
   - Or, compile and run manually:
     ```bash
     javac -d bin src/*.java
     java -cp bin Main
     ```

### Usage

- Launch the application.
- Register as a new user or login as an existing user/admin.
- Browse, search, borrow, and return books.
- Admins can manage books and users through the admin dashboard.

## Screenshots

_Add screenshots here to showcase the UI and features._

## Contributing

Contributions are welcome! Please fork the repository and submit a pull request for review.

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.

## Contact

For any questions or suggestions, feel free to open an issue or contact the repository owner.

## Group Members
1. H.K.I.M.Rupawansha -       2021s18965 - IT & Management
2. S.K.T.D Jayathissa -       2021s18666 - IT & Management
3. A.A. R.R. Adhikari -       2021s18744 - Electronics and IT
4. W.K.M.S.R.Wickramasinghe - 2021s19033 - IT & Management
5. ⁠C.V.B. Rasnakawewa -       2021s18694 - IT & Management
6. ⁠C.C.Bandaranayake-         2021s18772 - IT & Management