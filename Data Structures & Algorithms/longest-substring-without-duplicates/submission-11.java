class Solution {
    public int lengthOfLongestSubstring(String s) {
        char[] arr = s.toCharArray();
        int left = 0;
        int res = 0;
        Set<Character> set = new HashSet<>();

        for (int right = 0; right < arr.length; right++) {

            while (set.contains(arr[right])) {
                set.remove(arr[left]);
                left++;
            }
            set.add(arr[right]);
            res = Math.max(res, right - left + 1);
        }
        return res;
    }
}
