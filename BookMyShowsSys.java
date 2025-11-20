import java.sql.*;
import java.util.*;

import config.DataBaseConfig;

public class BookMyShowsSys {
    Scanner sc = new Scanner(System.in);

    public void displayMovies(){
        try{
            Connection con = DataBaseConfig.getConnection();
            Statement stmt = con.createStatement();
            ResultSet res = stmt.executeQuery("select * from movies");

            System.out.println("--------------Available Movies--------------");

            while(res.next()){
                System.out.println(res.getInt("movie_id")
                 + ". "+ res.getString("title")
                 +" (" +res.getString("genre")+ ")");
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void displayTheaters(String city){
        try{
            Connection con = DataBaseConfig.getConnection();
            PreparedStatement stmt = con.prepareStatement("select * from theaters where city = ?");
            stmt.setString(1, city);
            ResultSet res = stmt.executeQuery();

            System.out.println("Theaters in "+city+":");

            while(res.next()){
                System.out.println(res.getInt("theater_id")
                +". "+res.getString("name"));
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void displayShows(int movieId, int theaterId){
        try{
            Connection con = DataBaseConfig.getConnection();
            PreparedStatement stmt = con.prepareStatement("select * from shows where movie_id = ? and theater_id = ?");
            stmt.setInt(1, movieId);
            stmt.setInt(2, theaterId);
            ResultSet rs =  stmt.executeQuery();

            System.out.println("Available Shows");

            while(rs.next()){
                System.out.println(rs.getInt("show_id")
                                  + ". "+rs.getString("timing")
                                  +" - Seats available:"+rs.getString("available_seats"));
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void bookTicket(int userId, int showId, List<String> selectedSeats){
        try{
            Connection con = DataBaseConfig.getConnection();
            con.setAutoCommit(false);

            boolean alreadyBookedSeat = false;
            for(String seat:selectedSeats){
                PreparedStatement stmt = con.prepareStatement("select * from seat where seat_number = ? and show_id = ?");
                stmt.setString(1, seat);
                stmt.setInt(2, showId);
                ResultSet rs = stmt.executeQuery();
                if(rs.next() && rs.getBoolean("is_booked")){
                    alreadyBookedSeat = true;
                    System.out.println("seat "+seat+" is already booked. Choose another seat");
                }
            }
            if(alreadyBookedSeat){
                System.out.println("Booking Failed! Some seats are already Booked.");
                con.rollback();
                return;
            }

            for(String seat:selectedSeats){
                PreparedStatement stmt = con.prepareStatement("UPDATE seat SET is_booked = true WHERE seat_number = ? and show_id = ?");
                stmt.setString(1, seat);
                stmt.setInt(2, showId);
                stmt.executeUpdate();
            }

            double seatPrice = 200.0;
            double totalPrice = selectedSeats.size() * seatPrice;

            PreparedStatement stmt = con.prepareStatement("insert into bookings (user_id, show_id, seat_booked, total_price) values (?,?,?,?)");
            stmt.setInt(1, userId);
            stmt.setInt(2, showId);
            stmt.setString(3, String.join(",", selectedSeats));
            stmt.setDouble(4, totalPrice);
            stmt.executeUpdate();
            con.commit();
            System.out.println("Booking Successful, Seats: "+selectedSeats+" | Totol Price: "+totalPrice+".");

        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }
}
