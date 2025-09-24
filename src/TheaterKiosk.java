import java.util.Scanner;

public class TheaterKiosk {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int age;

        System.out.print("Enter your age: ");
        if (in.hasNextInt()) {
            age = in.nextInt();
            in.nextLine(); // clear buffer
        } else {
            String trash = in.nextLine();
            System.out.println("Invalid age: " + trash + ". Run again with a whole number.");
            return;
        }

        if (age >= 21) {
            System.out.println("You get a paper wrist band.");
        }
        // else: do nothing
    }
}
