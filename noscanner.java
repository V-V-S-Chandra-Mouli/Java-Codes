import java.io.*;

public class noscanner {
    public static void main(String[] args) throws IOException{
        BufferedReader b = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter your name: ");
        String name = b.readLine();

        System.out.print("Enter your city: ");
        String city = b.readLine();

        System.out.print("Enter your age: ");
        int age = Integer.parseInt(b.readLine());

        System.out.print("Enter your salary: ");
        double salary = Double.parseDouble(b.readLine());

        System.out.println("\n--- User Details ---");
        System.out.println("Name: " + name);
        System.out.println("City: " + city);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
    }
}
