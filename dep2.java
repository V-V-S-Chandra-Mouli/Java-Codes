import java.util.Scanner;

public class dep2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter "+n+"elements :" );
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("The duplicates are: ");
        boolean found = false;
        for(int i = 0;i<n;i++){
            for(int j = i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    System.out.println(arr[i]);
                    found = true;
                    break;
                }
            }
        }
        if(!found){
            System.out.println("No duplicates");
        }
        sc.close();
    }
}
