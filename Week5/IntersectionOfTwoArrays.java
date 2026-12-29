package Week5;

class IntersectionOfTwoArrays {
    public static void main(String[] args) {

        int [] a = {1, 2, 2, 3, 4, 6};
        int [] b = {2, 4, 6, 8, 12, 14};

        int n = a.length;
        int m = b.length;
        int k = 0;

        int [] res = new int[n+m];

        for(int i = 0; i<n; i++) {
            for(int j = 0; j<m; j++) {
                if(a[i]==b[j]) {
                    int flag = 1;
                    
                    for(int l = 0; l<k; l++) {
                        if(a[i]==res[l]) {
                            flag = 0;
                            break;
                    }
                }
                    if(flag == 1) {
                    res[k] = a[i];
                    k++;
                }
            }
        }
        }

        for(int i =0; i<k; i++) {
            System.out.print(res[i] + " ");
        }
        
    }
}
