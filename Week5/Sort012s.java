package Week5;

public class Sort012s {
    public void sort012(int[] arr) {
        
        int mid = 0;
        int left = 0;
        int right = arr.length-1;
        
        while(mid<=right) {
            if(arr[mid] == 1) {
                mid++;
            }
    else if(arr[mid] == 0) {
               int temp1 = arr[mid];
                arr[mid] = arr[left];
                arr[left] = temp1;
                mid++;
                left++;
            }
            else if(arr[mid] ==2) {
                int temp2 = arr[mid];
                arr[mid] = arr[right];
                arr[right]= temp2;
                right--;
            }
            
        }
    }
}

