package patterns;

public class ILAT {
    public static void main(String[] args){
        int n=3;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=2*i-1;j++){
                System.out.print(" ");
            }
            for(int k=1;k<=n-i+1;k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
