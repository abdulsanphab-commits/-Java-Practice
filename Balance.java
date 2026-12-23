import java.util.Scanner;

public class Balance {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String shortcode;

        System.out.println("Enter Code:");
        shortcode=input.nextLine();

        if(shortcode.equals("*14240#")) {

            System.out.println("Welcome to COMSSU Network");
            System.out.println("1. Check Balance");
            System.out.println("2. Buy Data");
            System.out.println("3. Send Money");
            System.out.println("4. Exit");

            System.out.println("Select an option:");
            int option;
            option = input.nextInt();

            switch (option) {

                case 1:
                    System.out.println("Your balance is Le 50.00");
                    break;

                case 2:
                    System.out.println("1. For this number");
                    System.out.println("2. For other number");
                    break;

                case 3:
                    System.out.println("Enter your PIN:");
                    break;

                case 4:
                    System.out.println("Thank you for using COMSSU");
                    break;

                default:
                    System.out.println("Invalid option");

                    input.close();
            }
        }
    }
}
