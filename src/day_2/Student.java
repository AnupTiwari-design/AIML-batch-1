package day_2;
public class Student {
    int roolno;
    String name;
    Student(){
        System.out.println("default");
    }
  public Student(int roolno,String name){
        this();
        this.roolno=roolno;
        this.name=name;
    }
    void display(){
        System.out.println("roolno =" +roolno +"name"+name);
    }

    public static void main(String[] args) {


      Student s1=new Student(2,"Ankit");
      s1.display();

      Student s2=new Student(3,"Abhi");

    }
}
