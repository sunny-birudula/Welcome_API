package LogicalPrograms;

public class StrongNumber {
    public static void main(String[] args) {
        int n = 145;
        int temp1 = n;
        int sum = 0;
        while (temp1 > 0) {
            int d = temp1 % 10;
            sum += factorial(d);
            temp1 = temp1 / 10;
        }
        if (sum == n) {
            System.out.println("strong number");
        } else {
            System.out.println("not strong number");
        }
    }
      public static int factorial(int n){
          if(n==0||n==1){
              return 1;
          }
          return n*factorial(n-1);

        }

}
