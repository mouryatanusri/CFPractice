class PowerCalculation {
    static void NumPower(int n, int p, int i, int pow) {
        if(i >= p) {
            System.out.print(pow);
            return;
        }
        pow = pow*n;
        NumPower(n, p, i+1, pow);
    }
    public static void main(String[] args) {
       NumPower(2, 3, 0, 1);
    }
} 
/* class PowerCalculation {
    static int function(int n, int p) {
        if(p==0) {
            return 1;
        }
        return n*function(n, p-1);
    }
    public static void main(String[] args) {
        System.out.print(function(2,3));
    }
} */
/* class PowerCalculation {
    static void NumPower(int n, int p, int pow) {
        if(p==0) {
            System.out.print(pow);
            return;
        }
        NumPower(n, p-1,pow*n);
    }
    public static void main(String[] args) {
       NumPower(2, 3, 1);
    }
} */