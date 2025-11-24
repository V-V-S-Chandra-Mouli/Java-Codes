import java.util.Scanner;

public class add {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.err.println("First String: ");
        String a = sc.nextLine();

        System.out.println("Enter 2nd String: ");
        String b = sc.nextLine();

        char[] char1 = a.toCharArray();
        char[] char2 = b.toCharArray();

        char[] result = new char[char1.length + char2.length];

        for(int i = 0; i < char1.length;i++){
            result[i] = char1[i];
        }
        for(int i = 0; i < char2.length;i++){
            result[char1.length + i] = char2[i];
        }

        System.out.print("Combined: ");
        for(char c : result){
            System.out.println(c);
        }
        sc.close();
    }
}
