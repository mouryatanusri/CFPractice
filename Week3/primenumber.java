package Week3;
import java.util.Scanner;

class primenumbers {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for(int i = 2; i<= n; i++) {
            int flag = 1;
        for (int j = 2; j< i; j++) {
            if(i%j == 0) {
                flag = 0;
                break;
            }
        }
        if(flag == 1) {
            System.out.println(i);
        }
      } 
      sc.close();  
    }
}


        
