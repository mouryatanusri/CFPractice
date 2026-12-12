public class palindrome {
    public static boolean isPalindrome(int[] arr) {
        // code here
        int i = 0;
 
        while(i < arr.length/2) {
            if(arr[i] != arr[arr.length - 1 - i]) {
                return false;
            }
            
            i++;
        } 
        return true;
    }
}
