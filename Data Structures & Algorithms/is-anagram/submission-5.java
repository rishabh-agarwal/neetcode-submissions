class Solution {
    public boolean isAnagram(String s, String t) {
        char[] a = s.toCharArray();
        Arrays.sort(a);
        char[] b =t.toCharArray();
        Arrays.sort(b);

        if (Arrays.toString(a).equals(Arrays.toString(b)))
            return true;
        else
            return false;
    }
}
