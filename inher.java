class Dad{
    void speak(){
        System.out.println("Dad Speaks with base voice");
    }
}

class Child extends Dad{
    void speak(){
        System.out.println("I speak with soft voice");
        super.speak();
    }
}

public class inher {
    public static void main(String[] args) {
        Child me = new Child();
        me.speak();
        me.speak();
    }
}
