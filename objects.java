class Student {
    String name;
    int marks;

    Student(String studentName, int studentMarks) {
        name = studentName;
        marks = studentMarks;
    }

    void checkResult() {
        if (marks >= 35) {
            System.out.println(name + " has Passed.");
        } else {
            System.out.println(name + " has Failed.");
        }
    }
}

public class objects {
    public static void main(String[] args) {
        // Creating objects of Student class
        Student s1 = new Student("Mouli", 80);
        Student s2 = new Student("Anu", 30);

        s1.checkResult(); 
        s2.checkResult(); 
    }
}