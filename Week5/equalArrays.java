package Week5;

import java.util.Arrays;

public class equalArrays {
    public boolean checkPermutation(int[] a, int[] b) {
        // code here
        int la = a.length;
        int lb = b.length;
        
        if(la != lb) {
            return false;
        }
        
        Arrays.sort(a);
        Arrays.sort(b);
        
        for(int i = 0; i<la; i++) {
            if(a[i]!=b[i]) {
                return false;
            }
        }
        return true;
    }
}

