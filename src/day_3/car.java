package day_3;

public interface car {
    void on();
    void off();
    //non abstarct method
   default void brand(){
        System.out.println("bmw");
    }

}
