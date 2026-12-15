class Solution {
    public boolean isAnagram(String s, String t) {
        char[] s_arr = s.toCharArray();
        char[] t_arr = t.toCharArray();
        
        Arrays.sort(s_arr);
        Arrays.sort(t_arr);
        
        if(Arrays.equals(s_arr, t_arr))
            return true;
        else 
            return false;
    }
}
