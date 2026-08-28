package day_7;

import java.util.HashMap;

public class example_hashmap {
    public static void main(String[] args) {
        HashMap<String,Integer>map=new HashMap<>();
        //insert
        map.put("A",10);
        map.put("B",20);
        map.put("c",30);

        //get  value of key
        System.out.println(map.get("A"));
        System.out.println(map.getOrDefault("c",0));
        map.containsKey("A");    // Check key exists
        map.containsValue(10);   // Check value exists
        map.remove("A");         // Remove
        map.size();              // Number of pairs


    }
}
