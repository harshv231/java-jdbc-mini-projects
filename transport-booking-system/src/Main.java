import java.sql.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static final String url = "jdbc:mysql://localhost:3306/mydb";
    public static final String username = "root";
    public static final String password = "9724543035H";
    public Connection connection;


    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
        }

        try{
            Connection connection = DriverManager.getConnection(url, username, password);
            connection.setAutoCommit(false);
            String busQuery = "UPDATE bus SET journey_booked = ?, boarding_city = ?, destination_city = ? WHERE bus_no = ? AND journey_booked IS NULL";
            String passengerQuery = "UPDATE Passenger SET amount = ?, boarding_city = ?, destination_city = ? , bus_no = ?, date = ? WHERE passenger_id = ? AND bus_no IS NULL";
            PreparedStatement preparedStatement = connection.prepareStatement(busQuery);
            PreparedStatement preparedStatement1 = connection.prepareStatement(passengerQuery);
            Scanner sc = new Scanner(System.in);
            System.out.println("This are the BUS available: ");
            available(connection);
//            String schedule = sc.next();
//            if(schedule.toUpperCase().equals("Y")){
//                ResultSet resultSet = preparedStatement.executeQuery();
//                while(resultSet.next()){
//                    int bus_no = resultSet.getInt("bus_no");
//                    int seatLeft = resultSet.getInt("capacity");
//                    String boarding_city = resultSet.getString("boarding_city");
//                    String destination_city = resultSet.getString("destination_city");
//                    System.out.println("Bus Number: "+bus_no);
//                    System.out.println("Seat Left: "+seatLeft);
//                    System.out.println("Starting Station: "+boarding_city);
//                    System.out.println("Destination Station: "+destination_city);
//                }
//            }
            System.out.println("Do you want to book the BUS(Y/N): ");
            String book = sc.next();
            if(book.toUpperCase().equals("Y")){
                System.out.println("Enter your ID: ");
                int passenger_id = sc.nextInt();
                while(!isPassengerAvailable(connection, passenger_id)){
                    System.out.println("Passenger_id is not in the database");
                    System.out.println("Enter your ID: ");
                    passenger_id = sc.nextInt();
                }
                System.out.println("Enter the bus_number which you want to book: ");
                int bus_no = sc.nextInt();
                while(!isAvailable(connection, bus_no)){
                    System.out.println("There is no bus of this number do the process again");
                    System.out.println("Enter the bus_number which you want to book: ");
                    bus_no = sc.nextInt();
                }
                sc.nextLine();
                System.out.println("Enter the Boarding Station: ");
                String boarding_station = sc.nextLine();
                System.out.println("Enter the Destination Station: ");
                String destination_station = sc.nextLine();
                System.out.println("The date you want to book the BUS: ");
                String journey_booked = sc.next();
                System.out.println("The amount for booking bus: ");
                int amount = sc.nextInt();
                preparedStatement.setString(1, journey_booked);
                preparedStatement.setString(2, boarding_station);
                preparedStatement.setString(3, destination_station);
                preparedStatement.setInt(4, bus_no);
                preparedStatement1.setInt(1, amount);
                preparedStatement1.setString(2, boarding_station);
                preparedStatement1.setString(3, destination_station);
                preparedStatement1.setInt(4, bus_no);
                preparedStatement1.setString(5, journey_booked);
                preparedStatement1.setInt(6, passenger_id);
                preparedStatement.executeUpdate();
                int busUpdated = preparedStatement1.executeUpdate();
                if(busUpdated > 0){
                    preparedStatement1.executeUpdate();
                    connection.commit();
                    System.out.println("Booking successfull");
                }else{
                    connection.rollback();
                    System.out.println("Bus already booked!");
                }
                System.out.println("----BOOKING CONFIRMED----");
                System.out.println("Passenger Id: "+passenger_id);
                System.out.println("Bus Number: "+bus_no);
                System.out.println("FROM: "+boarding_station);
                System.out.println("TO: "+destination_station);
                System.out.println("DATE: "+journey_booked);
                System.out.println("Amoutn: "+amount);
                System.out.println("-------------------------");
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
    public Main(){
        try{
            this.connection = DriverManager.getConnection(url, username, password);
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }

    }
    public static void available(Connection connection){
        try{
            String query = "SELECT * FROM bus WHERE journey_booked IS NULL";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            while(resultSet.next()){
                int bus_no = resultSet.getInt("bus_no");
                int capacity = resultSet.getInt("capacity");
                System.out.println("BUS_NUMBER: "+bus_no);
                System.out.println("BUS_CAPACITY: "+capacity);
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
    
    public static boolean isAvailable(Connection connection, int bus_no){
        try {
            String query = "SELECT * FROM bus WHERE bus_no = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, bus_no);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                return true;
            }else{
                return false;
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }

    public static boolean isPassengerAvailable(Connection connection, int passenger_id){
        try {
            String query = "SELECT * FROM Passenger WHERE passenger_id = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, passenger_id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                return true;
            }else{
                return false;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());;
        }
        return false;
    }
}