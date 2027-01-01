import java.util.*;

class ASCIIBasics {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        char[] charArr = new char[10];
        
        charArr = sc.next().toCharArray();
        
        charArr[1]= (char)(charArr[1] + 1);
        charArr[2]= (char)(charArr[2] + 1);
        charArr[3]= (char)(charArr[3] + 1);
        charArr[4]= (char)(charArr[4] + 1);
        
        System.out.println(charArr);
        sc.close();
    }
} 
    
