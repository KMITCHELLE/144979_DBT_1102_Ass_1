import java.util.Scanner;

public class Counter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int limit = input.nextInt();
        int count = 1;

        while (count <= limit) {
            System.out.println(count);
            count++;
        }
    }
}