class OptimizedstringPalindrome {
    public static void main(String[] args) {
        String str = "malayalajbjm";
            
        int i = 0;
        int j = str.length()-1;

        while(i<j) {
            if(str.charAt(i)!=str.charAt(j)) {
                System.out.print("Not a Palindrome");
                return;
            }
            i++;
            j--;
        }
        System.out.print("Is a Palindrome");
    }
} 