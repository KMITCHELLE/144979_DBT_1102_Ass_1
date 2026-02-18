import java.util.Scanner;

public class HeightCategory {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your height in decimal feet (e.g., 5.8): ");
        double height = input.nextDouble();

        final double FIVE_FT_SEVEN = 5.0 + (7.0 / 12.0);

        if (height >= 6.0) {
            System.out.println("Tall");
        } else if (height >= FIVE_FT_SEVEN && height < 6.0) {
            System.out.println("Average");
        } else {
            System.out.println("Short");
        }

        input.close();
    }
}