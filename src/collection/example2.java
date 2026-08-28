package collection;

import java.util.ArrayList;

public class example2 {
    public static void main(String[] args) {
        ArrayList<Person>list=new ArrayList<>();
        list.add(new Person("xyx",10,1000));
        list.add(new Person("abc",11,1000));
        System.out.println(list.get(1).salary);
    }
}
