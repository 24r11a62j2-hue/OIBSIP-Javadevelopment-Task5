import java.sql.*;
import java.util.Scanner;

public class Login {

    public static boolean adminLogin() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Admin Username: ");
            String username = sc.nextLine();

            System.out.print("Admin Password: ");
            String password = sc.nextLine();

            PreparedStatement ps =
                con.prepareStatement(
                "SELECT * FROM admin WHERE username=? AND password=?");

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                System.out.println("Admin Login Successful");
                return true;
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        System.out.println("Invalid Login");
        return false;
    }
}
