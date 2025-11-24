import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class newww {
    public static void main(String[] args) throws IOException{
        BufferedReader b = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter Name");
        String name = b.readLine(); 

        System.out.println("Enter Age: ");
        int age = Integer.parseInt(b.readLine());

        System.out.println("Person's name is: "+name);
        System.out.println("person's Age is : "+age);
    }
}
