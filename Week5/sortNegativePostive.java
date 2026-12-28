package Week5;

public class sortNegativePostive {
    public void segregateElements(int[] arr) {
        // code here
        //Track Positive integers
        int n = arr.length;
        int j = 0;
        int [] brr = new int[n];
        for(int i = 0; i<n; i++) {
            if(arr[i]>=0) {
                brr[j] = arr[i];
                j++;
            }
        }
        //Track Negative numbers
        for(int i = 0; i<n; i++) {
            if(arr[i] < 0) {
                brr[j] = arr[i];
                j++;
            }
        }
        for(int i = 0; i<n; i++) {
            arr[i] = brr[i];
        }
    }
}

