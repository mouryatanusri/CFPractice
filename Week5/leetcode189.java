package Week5;

//Brute force method = TC : (kn)
class leetcode189 {
    public static void main(String[] args) {
        int [] arr = {8,1,2,6,9,12,3};
        int n = arr.length-1;
        int k = 100;
        k = k%arr.length;
        for(int j=1; j<=k; j++) {
        int temp = arr[n];

        for(int i = n; i > 0; i--) {
            arr[i] = arr[i-1];
        }
        arr[0] = temp;
        }
        for( int i = 0; i <=n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
/* class Solution {
    public void rotate(int[] nums, int k) {

        int n = nums.length;
        int j = 0;
        int [] b = new int[n];
        k = k % n;

        for(int i = n-k; i < n; i++) {
            b[j] = nums[i];
            j++;
        }

        for(int i = 0; i < n-k; i++) {
            b[j] = nums[i];
            j++;
        }
        
        for(int i = 0; i < n; i++) {
            nums[i] = b[i];
        }

    }
} */

/* 
//Expected Optimal Solution 
    class Solution {
    public void rotate(int[] nums, int k) {

        int n = nums.length;
        k = k%n;

        reverse(nums, 0, n-1);
        reverse(nums, 0, k-1);
        reverse(nums, k, n-1);
    }
    public void reverse(int [] nums, int left, int right) {
        while( left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }
 }

*/