import java.sql.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static String url = "jdbc:mysql://localhost:3306/sharing";
    private static String username = "root";
    private static String password = "9724543035H";

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(ClassNotFoundException e){
            System.out.println(e.getMessage());
        }

        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            connection.setAutoCommit(false);
            String debitQuery = "UPDATE accounts SET balance = balance - ? WHERE account_num = ?";
            String creditQuery = "UPDATE accounts SET balance = balance + ? WHERE account_num = ?";
            PreparedStatement debitPreparedStatement = connection.prepareStatement(debitQuery);
            PreparedStatement creditPreparedStatement = connection.prepareStatement(creditQuery);
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the account_num: ");
            int account_num = sc.nextInt();
            System.out.println("Enter the amount: ");
            double amount = sc.nextDouble();

            debitPreparedStatement.setDouble(1, amount);
            debitPreparedStatement.setInt(2, account_num);
            creditPreparedStatement.setDouble(1, amount);
            creditPreparedStatement.setInt(2, 2);
            debitPreparedStatement.executeUpdate();
            creditPreparedStatement.executeUpdate();
            if(isSufficient(connection, amount, account_num)){
                connection.commit();
                System.out.println("Successfully transaction");
            }else{
                connection.rollback();
                System.out.println("Unsuccessfully transaction!");
            }
            creditPreparedStatement.close();
            debitPreparedStatement.close();
            connection.close();
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
    public static boolean isSufficient(Connection connection, Double amount, int account_num){
        try{
            String query = "SELECT balance FROM accounts WHERE account_num = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, account_num);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                double currentBalance = resultSet.getDouble("balance");
                if(amount > currentBalance){
                    return false;
                }else{
                    return true;
                }
            }
            resultSet.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }
}