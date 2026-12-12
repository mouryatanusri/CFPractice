import java.util.*;

class eachAdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the n value: ");
        int n = sc.nextInt();
        System.out.println("Enter the array values: ");
        int [] arr = new int[n];
        for(int i = 0; i<n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("The array values are: ");
        for(int i  = 0; i<n; i++) {
            arr[i] = arr[i] + 5;
            System.out.print(arr[i] + " ");
        }
        sc.close();
    }
}

/*class eachAdd {
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5};

        for(int i = 0; i < arr.length; i++) {
            arr[i] = arr[i] + 5;
            System.out.print(arr[i] + " ");
        }
    }
} */