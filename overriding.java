class animal{
    void eats(){
            System.out.println("Animal eats meat");
    }
}

class rabbit extends animal{
    void eats(){
        System.out.println("Rabbit eats only grass");
    }
}

public class overriding {
    public static void main(String[] args) {
        animal mynewrabbit = new rabbit();
        mynewrabbit.eats();
    }
}
