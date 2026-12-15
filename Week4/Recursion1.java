//Approach 1 - Declare n as static 

/* class Recursion1 {

    static int n = 5;
    static void print(int i) {
        if(i==n+1) {
            return;
        }
            System.out.print(i + " ");
            print(i+1);  
     }
    
    public static void main(String[] args) {
        print(1);
    }
} */

//Approach 2 - Introduce n inside as parameters.

class Recursion1 {

    static void print(int i, int n) {
        if(i>n) {
            return;
        }
        System.out.print(i + " ");
        print(i+1,n);
    }
    public static void main (String[] args) {
        print(1,5);
    }
}