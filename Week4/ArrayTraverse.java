class ArrayTraverse {
   
    static int printArrayRecur(int [] arr, int n, int i, int target) {
        
        if(i >= n) {
            return -1;
        }
        
        if(arr[i]==target) {
            return i;
        } 
        
        else {
        return printArrayRecur(arr, n , i+1, target);
        }
    }

    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5};
        System.out.print(printArrayRecur(arr, 5 , 0, 2));
    }
}