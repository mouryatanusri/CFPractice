class TriangularNumber {
    int isTriangular(int n) {
        // code here
        int sum = 0;
        for(int i = 1; i <= n; i++) {
            sum = sum + i;
            
            if(sum == n) {
            return 1;
        }
        
        if(sum > n) {
            return 0;
            } 
        }
        return 0;
    }
}