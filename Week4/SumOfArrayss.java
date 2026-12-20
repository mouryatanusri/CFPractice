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
/* Simplified Solution
class ArraySum {
    static int SumArr(int [] arr, int n, int i) {
        if(i >= n) {
            return 0;
        }
        return arr[i] + SumArr(arr, n, i+1);
    }
    public static void main(String[] args) {
        int [] arr = {5, 10, 15};
        System.out.print(SumArr(arr, arr.length, 0));
    }
} */