import java.util.*;

public class BookMyShows {
    public static void main(String[] args) {
        BookMyShowsSys mbs = new BookMyShowsSys();
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter City:");
        String city = sc.next();
        mbs.displayTheaters(city);


        System.out.println("Enter Theater Id and Movie Id for booking: ");
        int theaterId = sc.nextInt();
        int movieId = sc.nextInt();
        mbs.displayShows(movieId, theaterId);

        System.out.println("Enter Show Id and Number of seats");
        int showId = sc.nextInt();
        List<String> ss = Arrays.asList("A1", "A2");

        mbs.bookTicket(1, showId, ss);
    }
}
