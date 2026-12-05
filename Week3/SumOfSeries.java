// 1, 3, 6, 10, 15, 21...
class SumOfSeries {
    public static void main(String[] args) {
        int n = 5;
        int series = 0;
        int sum = 0;
        for(int i = 1; i<=n; i++) {
            series = series + i;
            sum = sum + series;
        }
        System.out.print(sum);
    }
}