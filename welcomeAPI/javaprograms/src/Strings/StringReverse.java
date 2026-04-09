package Strings;

public class StringReverse {
    public static void main(String[] args) {
        String s="apple";
        char ch[]=s.toCharArray();
        for(int i=ch.length-1;i>=0;i--){
            System.out.print(ch[i]+" ");
        }
    }
}
