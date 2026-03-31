import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Bus {
    int bus_num;
    String dateBooked;
    int capacity;
    String startingPoint;
    String endingPoint;

    public static void main(String[] args) {
        try{
            Main main = new Main();
            String query = "INSERT INTO bus(bus_no, capacity) VALUES (?, ?)";
            PreparedStatement preparedStatement = main.connection.prepareStatement(query);
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter bus number: ");
            int bus_num = sc.nextInt();
            System.out.println("Enter bus capacity: ");
            int capacity = sc.nextInt();
            sc.nextLine();
//            System.out.println("Enter the starting point: ");
//            String starting_point = sc.nextLine();
//            System.out.println("Enter the ending point: ");
//            String ending_point = sc.nextLine();
            preparedStatement.setInt(1, bus_num);
            preparedStatement.setInt(2, capacity);
//            preparedStatement.setString(3, starting_point);
//            preparedStatement.setString(4, ending_point);
            preparedStatement.executeUpdate();

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
