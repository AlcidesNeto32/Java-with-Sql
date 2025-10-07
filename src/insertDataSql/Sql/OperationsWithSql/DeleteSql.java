package insertDataSql.Sql.OperationsWithSql;

import insertDataSql.Sql.DataBaseOperations;
import insertDataSql.Sql.DbIntegrityException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteSql {
    private static final String URL = "jdbc:mysql://localhost:3306/cars";
    private static final String USER = "root";
    private static final String PASSWORD = "NET.CoM123";

    public static void main(String[] args) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;

        try{
            connection = DataBaseOperations.getConnection(URL,USER,PASSWORD);
            preparedStatement = connection.prepareStatement(
                    "DELETE FROM honda_cars " +
                            "where " +
                            "(car_id = 1)"
            );
            int rows = preparedStatement.executeUpdate();
            if (rows > 0){
                System.out.println("Done!");
            }
        } catch(SQLException e){
            throw  new DbIntegrityException(e.getMessage());
        }
        finally {
            DataBaseOperations.ClosePreparedStatement(preparedStatement);
            DataBaseOperations.CloseConnection(connection);
        }
    }
}
