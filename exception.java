import java.util.Scanner;

public class exception {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to divide 100: ");
        int n = sc.nextInt();
        try{
            int result = 100 % n;
            System.out.println("Result: "+result);
        }catch(ArithmeticException e){
            System.out.println("Cannot divide with Zero");
        }finally{
            System.out.println("Prints always");
        }
        sc.close();
    }
}
