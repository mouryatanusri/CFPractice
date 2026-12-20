class SumOfArrayss {
    static int ArraySum(int [] arr, int sum, int n, int i) {
        if(i >= 5) {
            return sum;
        }
        sum = sum + arr[i];
        return ArraySum(arr, sum, n, i+1);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.print(ArraySum(arr, 0, arr.length, 0));
    }
}