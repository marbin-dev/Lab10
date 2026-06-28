import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("""
                       Main Menu
                    
                    1. DVD Problem
                    2. AGE problem
                    3. Exit
                    
                      Choose an option.
                    
                    """);

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    dvdProblem();
                    break;
                case "2":
                    ageProblem();
                    break;
                case "3":
                    running = false;
                    break;
                default:
                    System.err.println("Invalid Input");
            }
        }
        System.out.println(" BYEEE ");

    }

    private static void dvdProblem() {
        boolean run = true;
        while (run) {
            try {
                System.out.println(" What is the price of the DVD player?: ");

                double dvdPrice = scanner.nextDouble();
                scanner.nextLine();
                double total = dvdPrice * 1.085;

                System.out.println(" Your Total Is : " + total);

                System.out.println(" Would you like to continue? Y/N");
                String choice = scanner.nextLine();

                if (choice.equalsIgnoreCase("n")) {
                    run = false;
                } else if (choice.equalsIgnoreCase("y")) {
                    run = true;
                } else {
                    System.err.println("invalid");
                }

            } catch (InputMismatchException ime) {
                System.err.println("invalid");
            }
        }


    }

    private static void ageProblem() {
        boolean running = true;

        while (running) {
            try {
                System.out.print("Enter Birth Year: ");
                int birthYear = scanner.nextInt();

                System.out.print("Enter Birth Month (JAN-1, FEB-2, MAR-3...): ");
                int birthMonth = scanner.nextInt();

                System.out.print("Enter Current Year: ");
                int currentYear = scanner.nextInt();

                System.out.print("Enter Current Month (JAN-1, FEB-2, MAR-3...): ");
                int currentMonth = scanner.nextInt();

                if (birthMonth < 1 || birthMonth > 12 || currentMonth < 1 || currentMonth > 12) {
                    System.err.println("Invalid month. Month must be 1-12.");
                } else if (birthYear > currentYear) {
                    System.err.println("Invalid year. Birth year cannot be after current year.");
                } else {
                    int age = currentYear - birthYear;

                    if (currentMonth < birthMonth) {
                        age--;
                    }

                    System.out.println("Age: " + age);

                    System.out.print("CONTINUE(Y/N)? ");
                    String answer = scanner.next();

                    if (answer.equalsIgnoreCase("N")) {
                        running = false;
                    }
                }

            } catch (InputMismatchException ime) {
                System.err.println("Invalid input. Please enter numbers only.");
                scanner.nextLine();
            }
        }

    }
}
