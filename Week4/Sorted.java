class Sorted {
    static boolean SortedArray(int [] arr, int i, int n) {
        if(i >= n) {
            return true;
        }
        if(arr[i] > arr[i+1]) {
            return false;
        }
        return SortedArray(arr, i+1, n);
    }
    public static void main(String[] args) {
        int [] arr = {1, 2, 3, 5, 7, 2, 1};
        System.out.print(SortedArray(arr, 0, arr.length-1));
    }
    
}