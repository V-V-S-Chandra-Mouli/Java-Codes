import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
    
        System.out.println("Enter the word: ");

        String original = sc.nextLine();
        String org = original.toLowerCase();
        String reverse = "";

        for (int i = org.length() - 1; i >= 0; i--){
            reverse += org.charAt(i);
        }
        if(org.equals(reverse)){
            System.out.println("Its palindrome");
        }
        else{
            System.out.println("Its not a palindrome");
        }
        sc.close();
    }
}
