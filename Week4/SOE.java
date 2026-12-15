class SOE {
    public static void main(String[] args) {
        int n = 100;
        int [] arr = new int[n+1];

        for(int i = 2; i < (int)Math.sqrt(n); i++) {
            if(arr[i]==0) {
                for(int j = i*2; j <= n; j = j+i) {
                    arr[j] = 1;
                }
            }
        }
        
        for(int i=2; i<=n; i++) {
            if(arr[i] == 0) {
                System.out.print(i + " ");
            }
        }
    }
}