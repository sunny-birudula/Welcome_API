package Arrays;
import java.util.Arrays;
public class RmoveDuplicates {
    public static void main(String[] args) {
        int a[]={12,32,43,43,12};
        Arrays.sort(a);
        int i=0;
        for(int j=i;j<a.length;j++){
            if(a[i]==a[j]){
                continue;
            }
            else{
                i++;
                a[i]=a[j];

            }
        }
        for(int k=0;k<=i;k++){
            System.out.print(a[k]+" ");
        }
    }
}
