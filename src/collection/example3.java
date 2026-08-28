package collection;
import java.util.LinkedList;
public class example3 {
    public static void main(String[] args) {
        LinkedList<String>list=new LinkedList<>();
        list.addFirst("Anup");
        list.addFirst("Akshay");
        list.addLast("Ananya");
        list.addLast("kumar");
        for(String s:list){
            System.out.println(s);
        }
        list.remove("Ananya");
        list.removeLast();
        list.removeFirst();

    }
}
