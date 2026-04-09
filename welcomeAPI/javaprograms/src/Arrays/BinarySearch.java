
package Arrays;
import java.util.Arrays;
public class BinarySearch {
    public static void min(String[] args){
        int a[]={1,21,323,45,454,312,12,23};
        int se=12;
        Arrays.sort(a);
        int low=0;
        int high=a.length-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(a[mid]==se){
                System.out.println("element found");
            }
            else if(a[mid]>se){
                high=mid-1;
            }
            else if(a[mid]<se){
                high=mid-1;
            }

            else{
                System.out.println("not found");
            }
        }
    }
}
