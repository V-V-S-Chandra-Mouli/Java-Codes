interface Animal {
    void eats();
    void walks();
}
interface Animal2 extends Animal {
    void sound();
}

class Dog implements Animal2{
    public void eats(){
        System.out.println("Dog is eating");
    }
    public void walks(){
        System.out.println("Dog is walking");
    }
    public void sound(){
        System.out.println("Dog is making noice");
    }
}

public class inter {
    public static void main(String[] args) {
        {
            Dog myDog = new Dog();
            myDog.eats();
            myDog.walks();
            myDog.sound();
        }
    }
}

