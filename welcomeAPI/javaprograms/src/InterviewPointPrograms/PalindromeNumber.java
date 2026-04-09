package InterviewPointPrograms;

public class PalindromeNumber {
    public static void main(String[] args) {
        int n=12321;
        int temp=n;
        int rev=0;

        while(temp>0){
            int d=temp%10;
            rev=rev*10+d;;
            temp=temp/10;
        }
        if(rev==n){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not Palindrome");
        }

    }
}
