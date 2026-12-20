class ArrayRecursion {
   
    static void printArrayRecur(int [] arr, int n, int i) {
        if(i >= n) {
            return ;
        }
        System.out.print(arr[i]);
        i = i+1;
        printArrayRecur(arr, n , i);
    }

    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5};
        printArrayRecur(arr, 5 , 0);
    }
}