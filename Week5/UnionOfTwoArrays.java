package Week5;
// Brute Force Approach
public class UnionOfTwoArrays {
    public static void main(String[] args) {
        
        int [] a = {1, 2, 2, 3, 4, 4, 5, 5, 5};
        int [] b = {6, 7, 7, 8, 8, 8, 8, 9, 10, 10};

        int n = a.length;
        int m = b.length;

        int k = 0;
        
        int [] res = new int[n+m];

        for(int i = 0; i<n; i++) {
            int flag = 1;
            for(int j = 0; j<k; j++) {
                if(a[i]==res[j]) {
                    flag = 0;
                    break;
                }
            }
            if(flag == 1) {
                res[k] = a[i];
                k++;
            }
        }
        
        for(int i = 0; i<m; i++) {
            int flag = 1;
            for(int j = 0; j<k; j++) {
                if(b[i]==res[j]) {
                    flag = 0;
                    break;
                }
            }
            if(flag == 1) {
                res[k] = b[i];
                k++;
            }
        }

        for(int i = 0; i<k; i++) {
            System.out.print(res[i] + " ");
        }

    }
}
//Declaring as a function 
/* class UnionOfTwoArrays {
    public static int UnionFunc(int [] a, int [] res, int k) {
    int n = a.length;
    for(int i = 0; i<n; i++) {
            int flag = 1;
            for(int j = 0; j<k; j++) {
                if(a[i]==res[j]) {
                    flag = 0;
                    break;
                }
            }
            if(flag == 1) {
                res[k] = a[i];
                k++;
            }
        }
    return k;
}
    public static void main(String[] args) {
        
        int [] a = {1, 2, 2, 3, 4, 4, 5, 5, 5};
        int [] b = {6, 7, 7, 8, 8, 8, 8, 9, 10, 10};

        int n = a.length;
        int m = b.length;

        int k = 0;
        
        int [] res = new int[n+m];

        k = UnionFunc(a, res, k);
        k = UnionFunc(b, res, k);

        for(int i = 0; i<res.length; i++) {
            System.out.print(res[i] + " ");
        }

    }
} */