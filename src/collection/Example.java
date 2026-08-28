package collection;
import java.util.ArrayList;
public class Example {
    public static void main(String[] args) {
        int arr[]=new int[5];
        arr[0]=1;
        ArrayList<Integer>list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(5);
        list.add(7);
        for (int i = 0; i <list.size() ; i++) {
            System.out.println(list.get(i));
        }
        //for each
        for(int i:list){
            System.out.println(i);
        }
        System.out.println(list);
        list.add(0,10);
        System.out.println(list);
        System.out.println(list.size());
        System.out.println(list.get(0));

        list.remove(0);
        list.clear();
        System.out.println(list.isEmpty());
    }
}
