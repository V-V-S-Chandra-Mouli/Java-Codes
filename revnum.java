import java.util.Scanner;

public class revnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to reverse: ");
        int org = sc.nextInt();
        int rev = 0;

        while(org!=0){
            int digit = org % 10;
            rev = rev * 10 + digit;
            org = org / 10;
        }
        System.out.println("Reversed Number is :" + rev);
        sc.close();
    }
}
