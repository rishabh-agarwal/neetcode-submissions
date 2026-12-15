class Solution {
    public boolean isPalindrome(String s) {
        char[] s_arr = s.toCharArray();
        StringBuilder sb = new StringBuilder();
        for(char c: s_arr){
            if(Character.isLetterOrDigit(c)){
                sb.append(c);
            }
        }

        String originalString = sb.toString();
        String reverseString = sb.reverse().toString();

        return originalString.equalsIgnoreCase(reverseString) ? true: false;
    }
}
