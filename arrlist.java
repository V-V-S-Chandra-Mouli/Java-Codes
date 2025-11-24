import java.util.ArrayList;

public class arrlist {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<Integer>();
        a.add(1);
        a.add(2);
        System.out.println(a);
        a.remove(1);
        a.add(3);
        System.out.println(a);

        ArrayList<String> cm = new ArrayList<>();
        cm.add("Hi "); //add
        cm.add("My ");
        cm.add("is anu");
        System.out.println(cm);

        cm.remove(2);  //remove
        System.out.println(cm);
        cm.set(1, "Mouli"); //update
        System.out.println(cm);
        System.out.println(a.size());
        System.out.println(cm.size());
        cm.clear();
        System.out.println(cm);
    }
}
