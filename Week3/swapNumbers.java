import java.util.Scanner;

class swapNumbers {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int a = sc.nextInt();
    int b = sc.nextInt();
    System.out.println("Before Swapping " + " a " + " = " + a + " and " + "b" + " = " + b);
    int temp = a;
    a = b;
    b = temp;
    System.out.print("After Swapping " + " a " + " = " + a + " and " + "b" + " = " + b);
    sc.close();
  }
}
