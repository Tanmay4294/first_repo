import java.util.Scanner;

public class index {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("hello world");
        printint(scanner);
        printname(scanner);
        scanner.close();
    }

    // Ask the user for an integer and print the entered value
    public static void printint(Scanner scanner) {
        System.out.print("Enter an integer: ");
        int value = scanner.nextInt();
        scanner.nextLine();
        System.out.println("You entered: " + value);
    }

    // Ask the user for their name and print the entered name
    public static void printname(Scanner scanner) {
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.println("You entered name: " + name);
    }
}