class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length()==0)
            return 0;
        if(s.length()==1)
            return 1;

        char[] arr = s.toCharArray();
        int max = 0;

        for(int i=0; i<arr.length; i++){
            int j=i;
            Set<Character> set = new HashSet<>();
            int curr = 0;
            while(j<arr.length){
                if(set.contains(arr[j])){
                    break;
                }
                else{
                    set.add(arr[j]);
                    curr++;
                    j++;
                }
                max = Math.max(max, curr);
            }
        }
        return max;
    }
}
