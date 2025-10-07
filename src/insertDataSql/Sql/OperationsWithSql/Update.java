package insertDataSql.Sql.OperationsWithSql;

import insertDataSql.Sql.DataBaseException;
import insertDataSql.Sql.DataBaseOperations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Update {
    private static final String URL = "jdbc:mysql://localhost:3306/cars";
    private static final String USER = "root";
    private static final String PASSWORD = "NET.CoM123";

    public static void main(String[] args) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            String query = "Update fordcars "
                    + "set horse_power = 449 "
                    + "where "
                    + "(car_id = 11)";
            //be careful always let  a space  between the end line! "set horse_power = 449 " <-  the space
            connection = DataBaseOperations.getConnection(URL, USER, PASSWORD);
            preparedStatement = connection.prepareStatement(
                    query);
            int rows = preparedStatement.executeUpdate();
            if (rows > 0) {
                System.out.println("Done! rows affected!");
            }
        } catch (SQLException e) {
            throw new DataBaseException(e.getMessage());
        } finally {
            DataBaseOperations.ClosePreparedStatement(preparedStatement);
            DataBaseOperations.CloseConnection(connection);
        }
    }
}
