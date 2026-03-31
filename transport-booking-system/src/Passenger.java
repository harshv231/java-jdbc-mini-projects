import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Passenger {
    int passenger_id;
    String name;
    int age;
    String dateBooked;
    Double amount;
    String startingPoint;
    String endingPoint;

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
        }


        try{
            String InsertQuery = "INSERT INTO Passenger(passenger_id, name, age) VALUES (?, ?, ?)";
            Main main = new Main();
            PreparedStatement preparedStatement = main.connection.prepareStatement(InsertQuery);
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter your id: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter your name: ");
            String name = sc.nextLine();
            System.out.print("Enter your age: ");
            int age = sc.nextInt();
            preparedStatement.setInt(1, id);
            preparedStatement.setString(2, name);
            preparedStatement.setInt(3, age);
            preparedStatement.executeUpdate();


        }catch(SQLException e){
            System.out.println(e.getMessage());
        }

    }
}
