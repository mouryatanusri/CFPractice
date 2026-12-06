/*class arrIter {
  public static void main(String[] args) {
    int [] arr = {21,22,23,24,25};
    int i = 0;
    while(arr.length > 0) {
      System.out.print(arr[i] + " ");
      i++;
      if(i==arr.length) {
        break;
      }
    }
  }
} */

class arrIterUsingWhile {
  public static void main(String[] args) {
    int [] arr = {21,22,23,24,25};
    int i = 0;
    while(i< arr.length) {
      System.out.print(arr[i] + " ");
      i++;
    }
  }
}