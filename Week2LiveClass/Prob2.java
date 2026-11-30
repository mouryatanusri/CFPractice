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