import java.util.Scanner;

public class arm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int a = sc.nextInt();
        int org = a;
        double res = 0;

        int digits = String.valueOf(a).length();
        
        while(a != 0){
            int digit = a % 10;
            res = res + Math.pow(digit, digits);
            a /= 10;
        }
        if(res==org){
            System.out.println("Armstrong");
        }else{
            System.out.println("Not an Armstrong");
        }
        sc.close();
    }
}
