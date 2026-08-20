package day_3;
public class Studnet {
    int id;
    static String college = "SNPSU";

    public Studnet(int id) {
        this.id = id;
    }

    public static void main(String[] args) {
        Studnet s1 = new Studnet(101);
        Studnet s2 = new Studnet(102);
        System.out.println(s1.college);
        System.out.println(s2.college);


    }
}
