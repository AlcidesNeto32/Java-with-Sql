package insertDataSql;

import insertDataSql.Sql.DataBaseException;
import insertDataSql.Sql.DataBaseOperations;

import java.sql.*;

public class Program {
    public static void main(String[] args) {
        String URL = "jdbc:mysql://localhost:3306/cars";
        String USER = "root";
        String password = "NET.CoM123";
        Connection connection = null;
        PreparedStatement preparedStatement = null;

        try{
            connection = DataBaseOperations.getConnection(URL,USER,password);

            preparedStatement = connection.prepareStatement(
                    "Insert into honda_cars"
                    + "(car_id,name,horse_power,price)"
                    + "VALUES"
                    + "(?,?,?,?)",
                    Statement.RETURN_GENERATED_KEYS);
            preparedStatement.setInt(1,13);
            preparedStatement.setString(2,"Honda Passport");
            preparedStatement.setInt(3,133);
            preparedStatement.setDouble(4,110000);
            int rows = preparedStatement.executeUpdate();
            if (rows > 0){
                System.out.println("Done!");
            }
        } catch (SQLException e){
           throw new DataBaseException(e.getMessage());
        } finally {
            DataBaseOperations.ClosePreparedStatement(preparedStatement);
            DataBaseOperations.CloseConnection(connection);
        }
    }
}
