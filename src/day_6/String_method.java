package day_6;

public class String_method {
    public static void main(String[] args) {
        String s="Anup";
        System.out.println(s.toLowerCase());
        System.out.println(s.toUpperCase());

        String s1="  Anup   ";
        System.out.println(s1.trim());//remove space from start and end

        System.out.println(s1.length());
        char str[]=s1.toCharArray();//convert string to character array
        System.out.println(str);
        System.out.println(s1.charAt(0));//o index value

        String s3="ABC";
        System.out.println("flow".startsWith("f"));

        String s4="Flower";
        System.out.println(s4.substring(0,3));

    }
}
