import java.util.Scanner;

public class charFreq {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string: ");
        String a = sc.nextLine();
        System.out.println("Enter tha char to search");
        char b = sc.next().charAt(0);   

        int count = 0;
        for(int i=0;i<a.length();i++){
            if(a.charAt(i)==b){
                count++;
                System.out.println(i + " ");
            }
        }
        System.out.println("Total occurensess of "+b+" is : "+count);
        sc.close();
    }
}
