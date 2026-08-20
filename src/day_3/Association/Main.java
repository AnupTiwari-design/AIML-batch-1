package day_3.Association;
class Student{
    String name;
    Student(String name) {
        this.name = name;

    }
}
class Teacher{
    String name;
    void teach(Student s) {
        System.out.println(name + " teaches " + s.name);
    }

}

public class Main {
    public static void main(String[] args) {
        Teacher t = new Teacher();
        t.name = "Anup";
        Student s = new Student("Rahul");
        t.teach(s);

    }
}
