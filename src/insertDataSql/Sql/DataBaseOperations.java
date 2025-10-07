package insertDataSql.Sql;

import java.sql.*;

public class DataBaseOperations {
    private static Connection conn = null;

    public static Connection getConnection(String url, String user, String password) {
        //Start the connection
        if (conn == null) {
            try {
                conn = DriverManager.getConnection(url, user, password);
            } catch (SQLException e) {
               throw new DataBaseException(e.getMessage());
            }
        }
        return conn;
    }

    public static void CloseConnection(Connection connection) {
        //Close the connection
        if (conn != null) {
            //if conn is different of null close him
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else{
            System.out.println("Can't close the connection");
        }
    }

    public static void CloseStatement(Statement statement){
        //Close the Statement
        if (statement != null){
            try {
                statement.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } else {
            System.out.println("Can't close the statement");
        }
    }

    public static void ClosePreparedStatement(PreparedStatement preparedStatement){
        //Close the preparedStatement
        if (preparedStatement != null){
            try {
                preparedStatement.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } else {
            System.out.println("Can't close the prepared statement");
        }
    }
}
