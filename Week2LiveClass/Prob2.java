package Week2LiveClass;

import java.util.Scanner;


class Prob2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();
            int count = 0;
            int start = n;
        
            for(int i = 1; i<=n; i++) {
                for (int j = 1; j<=n-count; j++) {
                    System.out.print(start);
            }
            System.out.println();
                count++;
                start--;
            }
        sc.close();
        }  
    }

    /* Solution 2
     import java.util.Scanner;


class Prob2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();
        
            for(int i = 1; i<=n; i++) {
                for (int j = 1; j<=n-i+1; j++) {
                    System.out.print(n-i+1);
            }
            System.out.println();
            }
        sc.close();
        }  
    } */