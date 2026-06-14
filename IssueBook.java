import java.sql.*;
import java.time.LocalDate;
import java.util.Scanner;

public class IssueBook {

    public static void issue() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("User ID: ");
            int userId = sc.nextInt();

            System.out.print("Book ID: ");
            int bookId = sc.nextInt();

            String sql =
                    "INSERT INTO issue_books(user_id,book_id,issue_date,return_date) VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setInt(2, bookId);
            ps.setDate(3, Date.valueOf(LocalDate.now()));
            ps.setDate(4,
                    Date.valueOf(LocalDate.now().plusDays(7)));

            ps.executeUpdate();

            System.out.println("Book Issued");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
