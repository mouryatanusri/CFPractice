/* class smallestSecondSmallest {
    public ArrayList<Integer> minAnd2ndMin(int[] arr) {
        // code here
        int smallest = arr[0];
        int secondSmallest = Integer.MAX_VALUE;
        
        for(int i = 0; i <arr.length; i++) {
            if(arr[i] < smallest) {
                smallest = arr[i];
            }
        }
        
        for(int i = 0; i< arr.length; i++) {
            if(arr[i] > smallest && arr[i] < secondSmallest) {
                secondSmallest = arr[i];
            }
        }
        
        ArrayList<Integer> result = new ArrayList<>();
        
        if(secondSmallest==Integer.MAX_VALUE) {
            result.add(-1);
            return result;
            
        } else {
            
        }
        
        result.add(smallest);
        result.add(secondSmallest);

        return result;
        
    }
} */
