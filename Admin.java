import java.sql.*;
import java.util.Scanner;

public class Admin {

    static Scanner sc = new Scanner(System.in);

    public static void addBook() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Title: ");
            String title = sc.nextLine();

            System.out.print("Author: ");
            String author = sc.nextLine();

            System.out.print("Category: ");
            String category = sc.nextLine();

            System.out.print("Quantity: ");
            int quantity = sc.nextInt();
            sc.nextLine();

            String sql =
                    "INSERT INTO books(title,author,category,quantity) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setString(3, category);
            ps.setInt(4, quantity);

            ps.executeUpdate();

            System.out.println("Book Added Successfully");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void viewBooks() {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs =
                    st.executeQuery("SELECT * FROM books");

            System.out.println("\nBOOK LIST");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("book_id") + " | " +
                        rs.getString("title") + " | " +
                        rs.getString("author") + " | " +
                        rs.getString("category") + " | " +
                        rs.getInt("quantity"));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteBook() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Book ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            PreparedStatement ps =
                    con.prepareStatement(
                            "DELETE FROM books WHERE book_id=?");

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Book Deleted");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}