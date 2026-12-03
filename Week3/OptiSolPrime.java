class OptiSolPrime {
    public static void main(String[] args) {
        int n = 2;
        int flag = 0;
        for(int i = 2; i<=Math.sqrt(n); i++) {
            if(n%i==0){
                flag = 1;
            }
        }
        if(flag == 0) {
            System.out.print("Prime Number");
        } 
        if(flag== 1) {
            System.out.print("Not a Prime Number");
        }
    }
}