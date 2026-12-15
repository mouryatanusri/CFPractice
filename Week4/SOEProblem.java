import java.util.*;

class SOEProblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of L: ");
        int l = sc.nextInt();

        System.out.print("Enter the value of R: ");
        int r = sc.nextInt();

        int sum = 0;
        
        int [] arr = new int[r+1];
        
        for(int i = 2; i <= (int)Math.sqrt(r); i++) {
            if(arr[i]==0) {
                for(int j = i*2; j<=r; j=i+j) {
                    arr[j]=1;
                }
            }
        }
        
        for(int i = l; i<= r; i++) {
            if(arr[i]==0) {
                sum = sum + i;    
            }
        }

        System.out.print(sum);
        sc.close();
    }
}