public static Connection getConnection() throws SQLException {

    String url = "jdbc:mysql://localhost:3306/student_management";

    String username = System.getenv("DB_USER");
    String password = System.getenv("DB_PASSWORD");

    if (username == null || password == null) {
        throw new SQLException(
            "Please configure DB_USER and DB_PASSWORD."
        );
    }

    return DriverManager.getConnection(url, username, password);
}
