package Week5;
//Brute Force Approach
import java.util.ArrayList;

public class ArrayLeaders {
    static ArrayList<Integer> leaders(int arr[]) {
        // code here
        int n = arr.length;
        int k = 0;
        
        int [] res = new int[n];
        
        for(int  i = 0; i<n-1; i++) {
            int flag = 1;
            for(int j = i+1; j<n; j++) {
                if(arr[i] < arr[j]) {
                    flag = 0;
                    break;
                }
            }
            if(flag == 1) {
            res[k] = arr[i];
            k++;
        }
    }
        
      res[k] = arr[n-1];
      k++;
      
      ArrayList<Integer> Result = new ArrayList<>();
      
      for(int i = 0; i<k; i++) {
          Result.add(res[i]);
      }
      return Result;
    }
}

//Optimized Approach 
/* class Solution {
    static ArrayList<Integer> leaders(int arr[]) {
        // code here
        int n = arr.length;
        int k = 0;
        
        int max = arr[n-1];
        
        int [] brr = new int[n];
        brr[k] = arr[n-1];
        
        ArrayList<Integer> Result = new ArrayList<>();
        
        for(int i = n-1; i>=0; i--) {
            if(arr[i] >= max) {
                max = arr[i];
                Result.add(max);
            }
        }
        Collections.reverse(Result);
        return Result;
    }
}
 */
