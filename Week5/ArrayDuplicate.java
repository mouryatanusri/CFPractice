package Week5;

import java.util.ArrayList;

public class ArrayDuplicate {
    public ArrayList<Integer> findDuplicates(int[] arr) {
        // code here
        int n = arr.length;
        int k = 0;
        int [] res = new int[n];
        
        for(int i = 0; i<n; i++) {
            for(int j =i + 1; j<n; j++) {
                if(arr[i] == arr[j]) {
                    int flag = 1;
                    
                    for(int h = 0; h<k; h++) {
                        if(res[h]==arr[i]){
                            flag = 0;
                            break;
                        }
                    }
                  if(flag == 1) {
                    res[k] = arr[i];
                    k++;
                }   
                }
                
            }
        }
        
        ArrayList<Integer> Result= new ArrayList<>();
        
        for(int i = 0; i<k; i++) {
            Result.add(res[i]);
        }
        return Result;
    }
}

