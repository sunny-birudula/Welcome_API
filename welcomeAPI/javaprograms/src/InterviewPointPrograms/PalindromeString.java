package InterviewPointPrograms;

public class PalindromeString {
    public static void main(String[] args) {
        String s="AMMAa";
        char[] arr=s.toCharArray();
        boolean flag=true  ;
        for(int i=0;i<arr.length;i++){

            for(int j=arr.length-1-i;j>=0;j--){
                if(arr[i]==arr[j]){
                    flag= false;
                    break;
                }
            }
        }
        if(flag == true){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not palindrome");
        }
    }
}

