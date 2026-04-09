package Strings;

public class STringPAlindrome {
    public static void main(String[] args) {
        String s="madam";
        char ch[]=s.toCharArray();
        boolean flag= false;
        for(int i=0;i<ch.length;i++){
            for(int j=ch.length-1;j>0;j--){
                if(ch[i]==ch[j]){
                  flag=true;
                  break;
                }
            }
        }
        if(flag==true){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not palindrome");
        }
    }
}
