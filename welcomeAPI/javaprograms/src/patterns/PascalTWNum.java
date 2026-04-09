package patterns;

public class PascalTWNum {
    public static void main(String[] args) {
        int n=4;
        for(int i=0;i<n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++){
                System.out.print(k);
            }
            for(int k=n-1;k>0;k--){
                System.out.print(k);
            }
            System.out.println();
        }
    }
}
