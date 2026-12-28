/**
 * TOPIC: JDBC — Java Database Connectivity
 *
 * HOW TO RUN (requires a database + JDBC driver):
 *   1. Install MySQL or use H2/SQLite for in-memory testing
 *   2. Add JDBC driver to classpath:
 *        javac -cp ".;mysql-connector-j-8.x.x.jar" JDBCDemo.java
 *        java  -cp ".;mysql-connector-j-8.x.x.jar" JDBCDemo
 *   3. Update DB_URL, DB_USER, DB_PASS below
 *
 * FOR QUICK PRACTICE (no install needed):
 *   Use H2 in-memory DB — download h2-2.x.x.jar from https://h2database.com
 *        javac -cp ".;h2-2.x.x.jar" JDBCDemo.java
 *        java  -cp ".;h2-2.x.x.jar" JDBCDemo
 *
 * KEY CONCEPTS:
 *   - DriverManager.getConnection()
 *   - Statement vs PreparedStatement (always prefer Prepared — prevents SQL injection)
 *   - ResultSet: iterate over query results
 *   - Transactions: commit, rollback
 *   - try-with-resources: auto-close Connection, Statement, ResultSet
 */
import java.sql.*;

public class JDBCDemo {

    // ── CONFIGURE YOUR DATABASE CONNECTION ───────────────────────────────
    // For H2 in-memory: use the values below as-is
    // For MySQL:        change to "jdbc:mysql://localhost:3306/mydb" + your credentials
    private static final String DB_URL  = "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1";
    private static final String DB_USER = "sa";
    private static final String DB_PASS = "";

    public static void main(String[] args) {

        // Use try-with-resources — connection auto-closes on exit
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {

            System.out.println("Connected to database: " + conn.getMetaData().getDatabaseProductName());
            System.out.println("Driver version:        " + conn.getMetaData().getDriverVersion());

            // Run all demos
            createTable(conn);
            insertRecords(conn);
            queryAllRecords(conn);
            queryWithCondition(conn);
            updateRecord(conn);
            deleteRecord(conn);
            batchInsert(conn);
            transactionDemo(conn);
            queryAllRecords(conn); // show final state
            dropTable(conn);

        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
            System.err.println("SQLState: "       + e.getSQLState());
            System.err.println("Error Code: "     + e.getErrorCode());
        }
    }

    // ── CREATE TABLE ──────────────────────────────────────────────────────
    static void createTable(Connection conn) throws SQLException {
        System.out.println("\n=== Creating Table ===");
        String sql = """
                CREATE TABLE IF NOT EXISTS students (
                    id      INT PRIMARY KEY AUTO_INCREMENT,
                    name    VARCHAR(100) NOT NULL,
                    subject VARCHAR(50),
                    marks   INT,
                    grade   CHAR(2)
                )
                """;
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Table 'students' created.");
        }
    }

    // ── INSERT USING PreparedStatement (prevents SQL injection) ──────────
    static void insertRecords(Connection conn) throws SQLException {
        System.out.println("\n=== Inserting Records ===");
        String sql = "INSERT INTO students (name, subject, marks, grade) VALUES (?, ?, ?, ?)";

        Object[][] data = {
            {"Alice",  "Math",    95, "A+"},
            {"Bob",    "Science", 78, "B+"},
            {"Carol",  "Math",    88, "A"},
            {"Dave",   "History", 65, "C+"},
            {"Eve",    "Science", 91, "A"},
        };

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            for (Object[] row : data) {
                pstmt.setString(1, (String) row[0]);
                pstmt.setString(2, (String) row[1]);
                pstmt.setInt(3,    (int)    row[2]);
                pstmt.setString(4, (String) row[3]);
                pstmt.executeUpdate();
                System.out.println("  Inserted: " + row[0]);
            }
        }
    }

    // ── SELECT ALL ────────────────────────────────────────────────────────
    static void queryAllRecords(Connection conn) throws SQLException {
        System.out.println("\n=== All Students ===");
        String sql = "SELECT * FROM students ORDER BY id";

        try (Statement stmt = conn.createStatement();
             ResultSet rs   = stmt.executeQuery(sql)) {

            System.out.printf("%-5s %-10s %-10s %5s %5s%n", "ID", "Name", "Subject", "Marks", "Grade");
            System.out.println("-".repeat(40));

            while (rs.next()) {
                System.out.printf("%-5d %-10s %-10s %5d %5s%n",
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("subject"),
                    rs.getInt("marks"),
                    rs.getString("grade")
                );
            }
        }
    }

    // ── SELECT WITH CONDITION ─────────────────────────────────────────────
    static void queryWithCondition(Connection conn) throws SQLException {
        System.out.println("\n=== Students with marks > 85 ===");
        String sql = "SELECT name, marks FROM students WHERE marks > ? ORDER BY marks DESC";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, 85);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    System.out.println("  " + rs.getString("name") + " — " + rs.getInt("marks"));
                }
            }
        }

        // Aggregate query
        String aggSql = "SELECT subject, AVG(marks) as avg_marks, COUNT(*) as count FROM students GROUP BY subject";
        try (Statement stmt = conn.createStatement();
             ResultSet rs   = stmt.executeQuery(aggSql)) {
            System.out.println("\n=== Average marks by subject ===");
            while (rs.next()) {
                System.out.printf("  %-10s avg=%.1f count=%d%n",
                    rs.getString("subject"),
                    rs.getDouble("avg_marks"),
                    rs.getInt("count"));
            }
        }
    }

    // ── UPDATE ────────────────────────────────────────────────────────────
    static void updateRecord(Connection conn) throws SQLException {
        System.out.println("\n=== Updating Record ===");
        String sql = "UPDATE students SET marks = ?, grade = ? WHERE name = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, 99);
            pstmt.setString(2, "A+");
            pstmt.setString(3, "Bob");
            int rows = pstmt.executeUpdate();
            System.out.println("  Rows updated: " + rows + " (Bob's marks → 99)");
        }
    }

    // ── DELETE ────────────────────────────────────────────────────────────
    static void deleteRecord(Connection conn) throws SQLException {
        System.out.println("\n=== Deleting Record ===");
        String sql = "DELETE FROM students WHERE name = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "Dave");
            int rows = pstmt.executeUpdate();
            System.out.println("  Rows deleted: " + rows + " (Dave removed)");
        }
    }

    // ── BATCH INSERT ──────────────────────────────────────────────────────
    static void batchInsert(Connection conn) throws SQLException {
        System.out.println("\n=== Batch Insert ===");
        String sql = "INSERT INTO students (name, subject, marks, grade) VALUES (?, ?, ?, ?)";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            String[][] batch = {
                {"Frank", "Math",    72, "B"},
                {"Grace", "Science", 85, "A"}
            };

            for (String[] row : batch) {
                pstmt.setString(1, row[0]);
                pstmt.setString(2, row[1]);
                pstmt.setInt(3, Integer.parseInt(row[2]));
                pstmt.setString(4, row[3]);
                pstmt.addBatch(); // queue it
            }

            int[] results = pstmt.executeBatch(); // execute all at once
            System.out.println("  Batch rows inserted: " + results.length);
        }
    }

    // ── TRANSACTION (commit / rollback) ───────────────────────────────────
    static void transactionDemo(Connection conn) throws SQLException {
        System.out.println("\n=== Transaction Demo ===");
        conn.setAutoCommit(false); // begin transaction manually

        try {
            String updateSql = "UPDATE students SET marks = marks + 5 WHERE subject = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(updateSql)) {
                pstmt.setString(1, "Math");
                int rows = pstmt.executeUpdate();
                System.out.println("  Updated " + rows + " Math students (+5 bonus marks)");
            }

            // Simulate checking a condition before committing
            String checkSql = "SELECT MAX(marks) FROM students";
            try (Statement stmt = conn.createStatement();
                 ResultSet rs   = stmt.executeQuery(checkSql)) {
                if (rs.next() && rs.getInt(1) > 200) {
                    throw new SQLException("Marks exceeded limit — rolling back!");
                }
            }

            conn.commit(); // all good — commit
            System.out.println("  Transaction committed successfully.");

        } catch (SQLException e) {
            conn.rollback(); // something went wrong — undo everything
            System.out.println("  Transaction rolled back: " + e.getMessage());
        } finally {
            conn.setAutoCommit(true); // restore auto-commit
        }
    }

    // ── DROP TABLE ────────────────────────────────────────────────────────
    static void dropTable(Connection conn) throws SQLException {
        System.out.println("\n=== Dropping Table ===");
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("DROP TABLE IF EXISTS students");
            System.out.println("Table dropped. Demo complete.");
        }
    }
}
