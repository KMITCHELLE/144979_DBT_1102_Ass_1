import java.util.Scanner;

public class NumberPattern {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int start = input.nextInt();

        for (int i = start; i >= 0; i--) {
            for (int j = i; j >= 0; j--) {
                System.out.print(j);
            }
            System.out.println(); // Moves to next line
        }
    }
}