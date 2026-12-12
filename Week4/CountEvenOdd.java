import java.util.*;

class CountEvenOdd  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();

        int [] arr = new int[n];
        System.out.println("Enter the array values: ");
        for(int i=0; i<n;i++) {
            arr[i] = sc.nextInt();
        }

        int EvenCount = 0;
        int OddCount = 0;

        for(int i = 0; i < arr.length; i++) {
            if(arr[i]%2==0) {
                EvenCount++;
            } else if(arr[i]%2!=0) {
                OddCount++;
            }
          }
        System.out.println("Count of Even Numbers: " + EvenCount);
        System.out.println("Count of Odd Numbers: " + OddCount);
        sc.close();
    }
} 

/* class CountEvenOdd {
    public static void main(String[] args) {
        int [] arr = {1,5,5,5,5};

        int EvenCount = 0;
        int OddCount = 0;
        
        for(int i = 0; i < arr.length; i++) {
            if(arr[i]%2==0) {
                EvenCount++;
            } else if(arr[i]%2!=0) {
                OddCount++;
            }
          }
          System.out.println("Count of Even Numbers: " + EvenCount);
          System.out.println("Count of Odd Numbers: " + OddCount);
      }
 } */
