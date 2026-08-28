package day_6;
public class pallindrome {
    public static boolean isPallindrome(String s){
        int left=0;
        int right=s.length()-1;
        String str=s.toLowerCase();
        while (left<right){
            if(str.charAt(left)!=str.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPallindrome("Madam"));
    }
}
