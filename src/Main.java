import java.util.Scanner;

public class Main {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        AuthService auth = new AuthService();

        while(true) {
            System.out.println("\n === LOGIN SYSTEM ===");
            System.out.println("1. Login ");
            System.out.println("2.Register ");
            System.out.println("3.Show User ");
            System.out.println("4.Exit ");
            System.out.println("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("username: ");
                    String loginUser = scanner.nextLine();
                    System.out.print("password: ");
                    String loginPass = scanner.nextLine();
                    if(auth.authenticate(loginUser, loginPass)) {
                        System.out.println("Login succesfull");
                    } else {
                        System.out.println("Invalid credentials.");
                    }
                    break;
                
                case 2:
                    System.out.println("choose username: ");
                    String newUser = scanner.nextLine();
                    System.out.println("Choose password: ");
                    String newPass = scanner.nextLine();
                    if(auth.register(newUser, newPass)) {
                        System.out.println("Registration completed");
                    } else {
                        System.out.println("username already taken");
                    }
                    break;
                
                case 3:
                    auth.showUser();
                    break;
                
                case 4:
                    System.out.println("GoodBye!");
                    scanner.close();
                    System.exit(0);
            
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
