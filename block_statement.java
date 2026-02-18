public class block_statement {
    public static void main(String[] args) {

        {
            int num1 = 10;
            int studentID = 144979; 
            int sum = num1 + studentID;

            System.out.println("The sum is: " + sum);
        } 
        
        System.out.println("Variables inside the block are not accessible here.");
    }
}