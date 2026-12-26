package Week5;

import java.util.List;

public class thirdMaxElement {
    public int thirdLargest(List<Integer> arr) {
        // code here
        int max = -1;
        int smax = -1;
        int tmax = -1;
        
        int maxIndex = -1;
        int smaxIndex = -1;
        
        //Finding largest element 
        for(int i = 0; i< arr.size(); i++) {
            if(arr.get(i) > max) {
                max = arr.get(i);
                maxIndex = i;
            }
        }
        //Second largest 
        for(int i = 0; i< arr.size(); i++) {
            if(arr.get(i) > smax && i!= maxIndex) {
                smax = arr.get(i);
                smaxIndex = i;
            }
        }
        //third largest
        for(int i = 0; i < arr.size(); i++) {
            if(arr.get(i) > tmax && i != maxIndex && i != smaxIndex) {
                tmax = arr.get(i);
            }
        }
        return tmax;
    }
}

