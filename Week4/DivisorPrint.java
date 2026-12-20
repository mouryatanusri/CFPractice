class DivisorPrint {
    static void funtion(int i, int n) {
        if(i > n) {
            return;
        }
        if(n%i==0) {
            System.out.print(i + " ");
        }
        funtion(i+1, n);
    }
    public static void main(String[] args) {
        funtion(1, 12);
    }
}