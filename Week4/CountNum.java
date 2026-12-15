class CountNum {
    static int count(int n) {
        if(n%10==n) {
            if(n==0) {
                return 0;
            } return 1;
        }
        if(n%10 >= 0) {
            return 1 + count(n/10);
        } return count(n/10);
    }
    public static void main(String[] args) {
        System.out.print(count(53543));
    }
}

// Optimzed version of the code
/* class CountNum {
    static int count(int n) {
        if(n%10==n) {
             return 1;
        }
            return 1 + count(n/10);
    }
    public static void main(String[] args) {
        System.out.print(count(53543));
    }
}
 */