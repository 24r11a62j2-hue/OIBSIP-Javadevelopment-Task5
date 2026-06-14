import java.sql.*;
import java.util.Scanner;

public class ReturnBook {

    public static void returnBook() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Book ID: ");
            int bookId = sc.nextInt();

            PreparedStatement ps =
                    con.prepareStatement(
                            "DELETE FROM issue_books WHERE book_id=?");

            ps.setInt(1, bookId);

            ps.executeUpdate();

            System.out.println("Book Returned");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}