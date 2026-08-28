package day_7;

import java.util.HashMap;

public class hashmap_ex {
    public static void main(String[] args) {
        HashMap<Character,Integer>map=new HashMap<>();
        String str = "programming";
        for(char ch:str.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
            }
        System.out.println(map);

        for(char ch:map.keySet())
            if(map.get(ch)==2){
                System.out.println(ch);
        }
    }
}
