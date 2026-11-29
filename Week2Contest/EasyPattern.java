package Week2Contest;

import java.util.*;

class EasyPattern {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int count = 1;
        for(int i = 1; i<=n; i++) {
            for(int j = count; j<=n*i; j++) {
                System.out.print(j);
            }
            System.out.println();
            count = count + n;
        }
        sc.close();
    }
}

