package Week5;
//Optimal Approach 
import java.util.*;

public class ifIEqualsElement {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            
            int n = sc.nextInt();
            
            for(int i = 0; i < n; i++) {
                int num = sc.nextInt();
                if(num == i) {
                    System.out.println(num);
                  }
            }
            
         sc.close();
    }
}
//My Aproach 
/* import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            
            int n = sc.nextInt();
            int [] arr = new int[n];
            
            for(int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
                if(arr[i] == i) {
                    System.out.println(arr[i]);
                  }
            }
        sc.close();
    }
}
*/