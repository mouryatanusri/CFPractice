public class minMaxProduct {

    public long minmaxProduct(int[] arr1, int[] arr2) {
        // code here
        int maxNum = arr1[0];
        
        for(int i = 0; i < arr1.length; i++) {
            if(arr1[i] > maxNum) {
                maxNum = arr1[i];
            }
        }
        
        int minNum = arr2[0];
        
        for(int i = 0; i < arr2.length; i++) {
            if(arr2[i] < minNum) {
                minNum = arr2[i];
            }
        }
        
        long result = (long) (minNum*maxNum);

        return result;
    }
}