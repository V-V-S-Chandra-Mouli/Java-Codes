public class overloading{
    int add(int a, int b){
        return a + b;
    }

    int add(int a, int b, int c){
        return a + b + c;
    }

    public static void main(String[] args) {
        overloading newAdd = new overloading();
        
        System.out.println(newAdd.add(3,5));
        System.out.println(newAdd.add(4,8,13));
    }
} 
