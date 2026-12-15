class Recursion2 {

    static void reverse(int n) {
        if(n==0) {
            return;
        }
        reverse(n-1);
        System.out.print(n);
    }
    public static void main (String[] args) {
        reverse(5);
    }
}