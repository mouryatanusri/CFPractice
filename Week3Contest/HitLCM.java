import java.util.*;

public class HitLCM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n1 = sc.nextInt(); 
        int n2 = sc.nextInt();
        
        int small = Math.min(n1,n2);
        int large = Math.max(n1,n2);
        
        int i = 1;
        while(true) {
            int multiple = i*small;
            
            if(multiple%large==0) {
                System.out.print(multiple);
                break;
            }
            i++;
        }
        
        sc.close();
    }
}
