/* class MinMax {
    public ArrayList<Integer> getMinMax(int[] arr) {
        // code Here
        int maxNum = arr[0];
        int minNum = arr[0];
        
        for(int i = 0; i< arr.length; i++) {
            if(arr[i] < minNum) {
                minNum = arr[i];
            }
        }
        
        for(int i = 0; i< arr.length; i++) {
            if(arr[i] > maxNum) {
                maxNum = arr[i];
            }
        }
        
        ArrayList<Integer> result = new ArrayList<>();
        result.add(minNum);
        result.add(maxNum);
        
        return result;
    }
}
*/