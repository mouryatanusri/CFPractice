class PerfectNum {
    public static void main(String[] args) {
        int n = 111;
        int sum = 1;
        for(int i = 2; i<=Math.sqrt(n); i++) {
            if(n%i==0){
                sum = sum + i;
                if(n/i!= 0) {
                    sum = sum + (n/i);
                }
            }
        }
        if(sum == n) {
            System.out.print("Perfect number");
        } else {
            System.out.print("NOT Perfect Number");
        }
    }
}