package Week5;
import java.util.*;
class removeDuplicates {

    ArrayList<Integer> removeDuplicate(int[] arr) {
        // code here
        int n = arr.length;
        int j = 0;
        
        for(int i = 0; i<n-1; i++) {
            if(arr[i] != arr[i+1]) {
                arr[j] = arr[i];
                j++;
            }
        }
        
        arr[j]=arr[n-1];
        
        ArrayList<Integer> result = new ArrayList<>();
        
        for(int i = 0; i<=j; i++) {
        result.add(arr[i]);
        }
        return result;
    }
}
