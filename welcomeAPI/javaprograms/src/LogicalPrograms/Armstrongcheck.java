package LogicalPrograms;

public class Armstrongcheck {
public static void main(String[] args){
    int n=1634;
    int temp1=n;
    int temp2=n;
    int count=0;
    int sum=0;
    while(temp1>0){
        int d= temp1%10;
        count++;
        temp1=temp1/10;
    }
    while(temp2>0){
        int d= temp2%10;
        sum+=(int)Math.pow(d,count);
        temp2=temp2/10;
    }
    if(sum==n){
        System.out.println("Palindrome");
    }
    else{
        System.out.println("Not a palindrome");
    }
}
}
