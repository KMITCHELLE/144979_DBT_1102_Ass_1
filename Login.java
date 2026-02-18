import java.util.Scanner;

public class Login {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int correctID = 123;
        String correctPass = "secret";
        
        int enteredID;
        String enteredPass;

        do {
            System.out.print("Enter Student Number: ");
            enteredID = input.nextInt();
            System.out.print("Enter Password: ");
            enteredPass = input.next();
        } while (!enteredPass.equals(correctPass));

        System.out.println("Access Granted");
    }
}
