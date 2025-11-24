class Car{
    private String seat;

    public String getseat(){
        return seat;
    }

    public void setseat(String newSeat){
        this.seat = newSeat;
    }
}

public class encapp {
    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.setseat("Reserved");
        System.out.println(myCar.getseat());
    }
}
