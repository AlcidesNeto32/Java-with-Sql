package insertDataSql.Sql.OperationsWithSql;

import insertDataSql.Sql.DataBaseException;
import insertDataSql.Sql.DataBaseOperations;

import java.sql.*;

public class InsertDataSql {
    private static final String URL = "jdbc:mysql://localhost:3306/school";
    private static final String USER = "root";
    private static final String password = "NET.CoM123";

    public static void main(String[] args) {
        Connection connection = null;
        Statement statement = null;
        PreparedStatement preparedStatement = null;

        try {
            connection = DataBaseOperations.getConnection(URL,
                    USER,
                    password);
            preparedStatement = connection.prepareStatement("Insert into student" +
                    "(student_id,name)" +
                    "values" +
                    "(?,?)",
            Statement.RETURN_GENERATED_KEYS);
            preparedStatement.setInt(1,20);
            //the one is the first '?'
            preparedStatement.setString(2,"João Leopoldo");
            //the two is the second '?'
            //This seems with a parameter of a method
            int rows = preparedStatement.executeUpdate();
            if (rows > 0){
                ResultSet rst = preparedStatement.getGeneratedKeys();
                while (rst.next()){
                    int id = rst.getInt(1);
                    System.out.println("Done! id: " + id);
                }
            } else {
                System.out.println("No rows affected");
            }

        } catch (SQLException e){
            throw new DataBaseException(e.getMessage());
        } finally {
            DataBaseOperations.ClosePreparedStatement(preparedStatement);
            DataBaseOperations.CloseConnection(connection);
        }
    }
}
