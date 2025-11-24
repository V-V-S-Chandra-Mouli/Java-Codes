import java.util.Scanner;

public class dup3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a string: ");
        String a = sc.nextLine();

        String result = "";

        for (int i = 0; i < a.length(); i++) {
            char ch = a.charAt(i);

            if (result.indexOf(ch) == -1) {
                result += ch;
            }
        }
        System.out.println("String after removing duplicates: " + result);
        sc.close();
    }
}
