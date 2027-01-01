import java.util.Scanner;

class CharacterArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[] charArr = new char[10];
        charArr = sc.next().toCharArray();
        System.out.println(charArr);
        System.out.print(charArr.length);
        sc.close();
    }
}