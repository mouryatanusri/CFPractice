//my solution
package Week5;
class RotateArrayby1Position {
    public static void main(String[] args) {
        int [] arr = {8,1,2,6,9,12,3};
        int i = 1;
        int temp = arr[arr.length - i];
        for(i = 1; i< arr.length; i++) {
            arr[arr.length - i] = arr[arr.length - 1 - i];
        }
        arr[0] = temp;
        for(i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}

//Another better approach
/* class RotateArrayby1Position {
    public static void main(String[] args) {
        int [] arr = {8,1,2,6,9,12,3};
        int n = arr.length-1;
        
        int temp = arr[n];

        for(int i = n; i > 0; i--) {
            arr[i] = arr[i-1];
        }
        arr[0] = temp;

        for(int i = 0; i <=n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
} */