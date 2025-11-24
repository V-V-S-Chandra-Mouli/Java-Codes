abstract class Vehicle{
    abstract void accelerate();

    void breaks(){
        System.out.println("Vehicle stopped");
    }
}

class Bike extends Vehicle{
    void accelerate(){
        System.out.println("Bike is moving");
    }
}

public class car {
    public static void main(String[] args) {
        Vehicle myBike = new Bike();
        myBike.accelerate();
        myBike.breaks();
    }
}
