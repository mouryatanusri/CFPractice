class ZeroCount {
    static int CountZero(int n) {
        if(n % 10 == n) {
            if(n == 0) {
            return 1; 
            } return 0;
        } 
    
        if(n%10 == 0) {
            return 1 + CountZero(n/10);
        } return CountZero(n/10);
    }
    public static void main(String[] args) {
        System.out.print(CountZero(20300000));
    }
}
