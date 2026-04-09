package Arrays;

public class MaxConsecutiveElement {
    public static void main(String[] args){
        int a[]={1,2,3,3,4,4,4,4,5,6};
        int count=0,maxi=0,element=0;
        for(int i=0;i<a.length-1;i++){
            if(a[i]==a[i+1]){
                count++;
            }
            else{
                count=1;
            }
            if(count>maxi){
                maxi=count;
                element=a[i];
            }
        }
        System.out.println("the element is "+element);
    }
}
