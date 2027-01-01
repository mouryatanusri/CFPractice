class ReverseString {
    public static void main(String[] args) {
        String name = "Tanusri";
        String copy = "";
        int n = name.length();
        for(int i = n-1; i>=0; i--) {
            copy = copy + name.charAt(i);
        }
        System.out.print(copy);
    }
}