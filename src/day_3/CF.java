package day_3;

public class CF extends Fan{
  public   void on(){
      System.out.println("fan is on");

    }
  public   void off(){
      System.out.println("fan is off");

    }

    public static void main(String[] args) {
        Fan ob=new CF();
        ob.on();
        ob.off();
        ob.diplay();
    }
}
