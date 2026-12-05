class middleof3 {
    int middle(int a, int b, int c) {
        // code here
       
        
        int greatest =Math.max(a, Math.max(b,c));
        int smallest = Math.min(a, Math.min(b,c));
        
        if(a < greatest && a > smallest) {
            return a;
        } else if(b < greatest && b > smallest) {
            return b;
        } else {
            return c;
        } 
        
        /* class Solution {
               int middle(int a, int b, int c) {
                   return a + b + c - Math.max(a, Math.max(b, c))
                                  - Math.min(a, Math.min(b, c));
               }
           } */
     }
}