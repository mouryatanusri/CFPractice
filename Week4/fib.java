import java.util.*;

class fib {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
    int a = 0;
    int b = 1;
    int sum = 0;

    if (n==1||n==0) {
    System.out.print(n);
    }
        
    for(int i = 2; i<= n; i++) {
        sum = a + b;
        a = b;
        b = sum;
    }
        System.out.print(sum);
        sc.close();
    }
}