import java.util.Scanner;
public class rev {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string to reverse");
        String original = sc.nextLine();

        String rev = "";
        for(int i= original.length()-1;i>=0;i--){
            rev = rev + original.charAt(i);
        }
        System.out.println("Reversed: "+ rev);
        sc.close();
    }
}
