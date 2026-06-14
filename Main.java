import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== DIGITAL LIBRARY =====");
            System.out.println("1. Admin Login");
            System.out.println("2. Exit");

            System.out.print("Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    if (Login.adminLogin()) {

                        while (true) {

                            System.out.println("\n===== ADMIN MENU =====");

                            System.out.println("1. Add Book");
                            System.out.println("2. View Books");
                            System.out.println("3. Delete Book");
                            System.out.println("4. Reports");
                            System.out.println("5. Logout");

                            System.out.print("Choice: ");

                            int ch = sc.nextInt();
                            sc.nextLine();

                            switch (ch) {

                                case 1:
                                    Admin.addBook();
                                    break;

                                case 2:
                                    Admin.viewBooks();
                                    break;

                                case 3:
                                    Admin.deleteBook();
                                    break;

                                case 4:
                                    Report.generate();
                                    break;

                                case 5:
                                    System.out.println("Logged Out");
                                    break;

                                default:
                                    System.out.println("Invalid Choice");
                            }

                            if (ch == 5)
                                break;
                        }
                    }

                    break;

                case 2:

                    System.out.println("Thank You");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}