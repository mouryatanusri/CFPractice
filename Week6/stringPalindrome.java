public class stringPalindrome {
    public static void main(String[] args) {
        String str = "malayalam";
        String copy = "";

        for(int i = str.length()-1; i>=0; i--) {
            copy = copy + str.charAt(i);
        }
        for(int i = 0; i<str.length(); i++) {
            if(copy.charAt(i) != str.charAt(i)) {
                System.out.print("Not a Palindrome");
            } 
        }
        System.out.print("Is a Palindrome");
    }
} 