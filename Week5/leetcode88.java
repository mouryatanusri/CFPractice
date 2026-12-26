package Week5;
//Copy + Arrays.sort()

import java.util.Arrays;

public class leetcode88 {
    public static void main(String[] args) {
        
        int [] nums1 = {1, 5, 3, 0 , 0 , 0};
        int [] nums2 = {4,6,2};
        
        int n = nums2.length;
        int m = nums1.length - n;
        
        for(int i = 0; i < n; i++) {
            nums1[m+i] = nums2[i];
        }
        
        Arrays.sort(nums1);
        for(int i = 0; i<nums1.length; i++) {
            System.out.print(nums1[i] + " ");
        }
    }
    
}

/* 
// Copy + Bubble sort
// import java.util.*;
class MergeSortedArray {
    public static void main(String[] args) {
        
        int [] nums1 = {1, 5, 3, 0 , 0 , 0};
        int [] nums2 = {4,6,2};

        int n = nums2.length;
        int m = nums1.length - n;
        int temp = 0;
        //copy 
        for(int i = 0; i < n; i++) {
            nums1[m+i] = nums2[i];
        }
        //Bubble sort
        for(int i = 0; i< nums1.length-1; i++) {
            for(int j = 0; j< nums1.length-i-1; j++) {
                if(nums1[j] > nums1[j+1]) {
                    temp = nums1[j];
                    nums1[j] = nums1[j+1];
                    nums1[j+1] = temp;
                }
             }
          }
        for(int i = 0; i< nums1.length; i++) {
            System.out.print(nums1[i] + " ");
        }
    }
} 
//Backward two pointer Merging
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1;

        while(i >= 0 && j >= 0) {
            if(nums1[i] > nums2[j]) {
                nums1[k] = nums1[i];
                i--;
            }
            else {
                nums1[k] = nums2[j];
                j--;
            }
            k--;
        }

        while(j >= 0) {
            nums1[k] = nums2[j];
            j--;
            k--;
        }
    }
}
    // Forward Merging 
    class ForwardMerge {
    public static void main(String[] args) {
        int[] nums1 = {1, 3, 5};
        int[] nums2 = {2, 4, 6};

        int m = nums1.length;
        int n = nums2.length;

        int[] temp = new int[m + n];

        int i = 0;
        int j = 0;
        int k = 0;

        // Compare both arrays
        while(i < m && j < n) {
            if(nums1[i] <= nums2[j]) {
                temp[k] = nums1[i];
                i++;
            }
            else {
                temp[k] = nums2[j];
                j++;
            }
            k++;
        }

        // Remaining elements of nums1
        while(i < m) {
            temp[k] = nums1[i];
            i++;
            k++;
        }

        // Remaining elements of nums2
        while(j < n) {
            temp[k] = nums2[j];
            j++;
            k++;
        }

        // Print merged array
        for(int x = 0; x < temp.length; x++) {
            System.out.print(temp[x] + " ");
        }
    }
}*/


