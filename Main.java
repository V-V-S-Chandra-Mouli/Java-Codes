abstract class Parent {
    abstract void show();
}
class Child extends Parent {
    void show() {
        System.out.println("Child class method");
    }
}
public class Main {
    public static void main(String[] args) {
        Parent p = new Child();
        p.show();
    }
}