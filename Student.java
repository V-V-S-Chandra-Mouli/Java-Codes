class Student{
    private int id;
    private String name;

    public void setId(int id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }

    int getid(){
        return id;
    }
    String getName(){
        return name;
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setId(101);
        s1.setName("Mouli");

        System.out.println(s1.getid());
        System.out.println(s1.getName());
    }
}