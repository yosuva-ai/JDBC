import java.sql.*;

public class Example {

//    Seven Steps:
//            1. Import the package
//            2. Load and register the driver
//            3. Establish a connection
//            4. Create a statement
//                1. Normal Statement
//                2. Prepared Statement 3.CallableStatement
//            5. Execute the query
//            6. Process the results
//            7. Close the connection

    public static void main(String[] args) throws SQLException {
//        Class.forName("com.mysql.cj.jdbc.Driver"); optional
        String url = "jdbc:mysql://localhost:3306/javadb";
        String username = "root";
        String password = "0406";
        Connection connection = DriverManager.getConnection(url, username, password);

        int roll_no = 4;
        String name = "Mills";
        String department = "EEE";
        String sql = "insert into student values(?, ?, ?)";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1,roll_no);
        statement.setString(2,name);
        statement.setString(3,department);

//        execute query() = dql(select) return type vanthu ResultSet
//        execute update() = dml(insert , update, delete)/ddl(create, alter, drop) return type vanthu int

        int val = statement.executeUpdate();
        System.out.println(val + " row/s affected");

        connection.close();
    }
}
