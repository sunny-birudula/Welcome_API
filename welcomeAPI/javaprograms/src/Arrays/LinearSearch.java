package Arrays;

public class LinearSearch {
    public static void main(String[] args) {
        int a[]={1,23,43,21,234,5453,65464,32};
        int se=32;
        boolean flag= false;
        for(int i=0;i<a.length;i++){
            if(a[i]==se){
               flag=true;
                break;
            }

        }
        if(flag==true){
            System.out.println("found");
        }
        else{
            System.out.println("not found");
        }
    }
}
