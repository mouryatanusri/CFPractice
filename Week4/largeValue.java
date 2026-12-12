/*import java.util.*;

class largeValue  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();

        int [] arr = new int[n];
        System.out.println("Enter the array values: ");
        for(int i=0; i<n;i++) {
            arr[i] = sc.nextInt();
        }

        int large = arr[0];

        for(int i = 0; i < n; i++) {
            if(large < arr[i]) {
                large = arr[i];
            }
          }
        System.out.println("Largest Value among all is: " + large);
        sc.close();
    }
} */

class largeValue {
    public static void main(String[] args) {

        int [] arr = {100, 300, 1000, 5, 91};

        int large = arr[0];
        
        for(int i = 0; i < arr.length ; i++) {
            if(large < arr[i]) {
            large = arr[i];
            }
        }

        System.out.print("The Largest Value is: " + large);
    }
}
