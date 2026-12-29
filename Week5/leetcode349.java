package Week5;

public class leetcode349 {
    public int[] intersection(int[] nums1, int[] nums2) {

        int n = nums1.length;
        int m = nums2.length;

        int [] res = new int[n+m];
        
        int k = 0;

        for(int i = 0; i<n; i++) {
            for(int j = 0; j<m; j++) {
                if(nums1[i] == nums2[j]) {
                    int flag = 1;
                    for(int h = 0; h<k; h++) {
                        if(res[h]==nums1[i]) {
                            flag = 0;
                            break;
                        }
                    }
                    if(flag == 1) {
                    res[k]=nums1[i];
                    k++;
                }
            }
        }
    }
    int [] result = new int[k];
    for(int i = 0; i<k; i++) {
        result[i]=res[i];
    }
    return result;
    }
} 

