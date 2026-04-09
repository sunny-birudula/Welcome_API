public class FibonacciSericies {
    public static void main(String[] args) {
        int n=5;
        int fn=0;
        int sn=1;
        for(int i=1;i<=n;i++){
            System.out.print(fn+" ");
            int temp=fn+sn;
            fn=sn;
            sn=temp;

        }

    }
}
