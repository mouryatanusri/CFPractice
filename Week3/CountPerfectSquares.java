//Optimized soltuion
class CountPerfectSquares {
    static int countSquares(int n) {
        // code here
        int count = 0;
        
        for(int i = 1; i*i< n; i++) {
                count++;
        }
        return count;
    }
}

/* My Solution
class Solution {
    static int countSquares(int n) {
        // code here
        int count = 0;
        
        for(int i = 1; i< n; i++) {
            if(Math.sqrt(i)%1==0) {
                count++;
            }
        }
        return count;
    }
} */