import java.util.ArrayList;

class arrList {
    public static void main(String[] args) {
        ArrayList<Integer> divisor = new ArrayList<>();

        int n = 20;

        for(int i = 1; i<=n; i++) {
            if(n%i==0) {
                divisor.add(i);
            }
        }
        System.out.print(divisor);
    }
}