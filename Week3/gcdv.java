/* class gcdv {
    public static int gcd(int a, int b) {
        // code here

        
        int gcdvv = 1;
        if(a<b) {
            for(int i = 2; i<= a; i++) {
                if(a%i==0 && b%i==0) {
                 gcdvv = i;
              }
           }
        }
        else if(a>b) {
            for(int i = 2; i<= b; i++) {
                if(a%i==0 && b%i==0) {
                    gcdvv = i;
            }
        }
            
    }
    
        else if(a==b) {
            for(int i = 2; i<= a; i++) {
                if(a%i==0 && b%i==0) {
                    gcdvv = i; 
                    
                } 
            
            }
        
        }
    
    return gcdvv;

    }
} */

// Optimazed Solution 

class gcdv {
    public static int gcd(int a, int b) {
        // code here
        while(b!=0) {
            int c = a%b;
            a = b;
            b = c;
        }
        return a;
    }
}