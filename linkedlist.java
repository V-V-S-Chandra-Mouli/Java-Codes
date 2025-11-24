import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;

public class linkedlist {
    public static void main(String[] args) {
        LinkedList<Integer> hi = new LinkedList<>();
        hi.add(1);
        hi.add(2);
        ArrayList<Integer> hii = new ArrayList<>(Arrays.asList(1,2,3,4,5,6));
        hi.addAll(hii);
        System.out.println(hi);
    }
}
