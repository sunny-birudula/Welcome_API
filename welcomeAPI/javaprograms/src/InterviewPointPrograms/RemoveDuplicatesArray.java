package InterviewPointPrograms;
import java.util.Arrays;
public class RemoveDuplicatesArray {
public static void main(String[] args) {
    int a[]={1,2,3,1,2,3};
    Arrays.sort(a);
    int i=0;
    for(int j=1;j<a.length;j++){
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

    }}
}
