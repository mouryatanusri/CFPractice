class sumOfArrays {
    public static void main(String[] args) {

        int sum = 0;
        int [] arr = {5,5,5,5,5};

        for(int i = 0; i< arr.length; i++) {
            sum = sum + arr[i];
        }
        System.out.print(sum);
    }
}

/* import java.util.*;

class sumOfArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int n = sc.nextInt();
        System.out.println("Enter the Array Values: ");
        int [] arr = new int[n];
        for(int i = 0; i< n; i++) {
            arr[i] = sc.nextInt();
        }
        
        int sum = 0;
        System.out.print("Sum of Array Values are: ");
        for(int i = 0; i< n; i++) {
            sum = sum + arr[i];
        }
        
        System.out.print(sum);
    }
} */