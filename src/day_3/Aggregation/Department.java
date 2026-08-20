package day_3.Aggregation;

public class Department {
    Teacher t;
    Department (Teacher t){
        this.t=t;
    }
    void dispaly(){
        System.out.println("Name "+t.name);
    }

    public static void main(String[] args) {
        Teacher ob=new Teacher("Aditya");
        Department ob1=new Department(ob);
        ob1.dispaly();
    }
}
