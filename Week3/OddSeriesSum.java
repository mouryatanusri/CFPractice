class OddSeriesSum {
    public static void main(String[] args) {
        
        int n = 5;
        int sum = 0;
        int series = 0;
        for(int i = 1; i<=n*2-1; i=i+2 ) {
              series  = series + i;
              sum = series + sum;
        }
      System.out.print(sum);
    }
}
