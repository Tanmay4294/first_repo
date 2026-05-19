import java.util.Scanner;

public class index {
    public static void main(String[] args) {
        printint();
    }

    public static void printint() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int value = scanner.nextInt();
        System.out.println("You entered: " + value);
        scanner.close();
    }
}