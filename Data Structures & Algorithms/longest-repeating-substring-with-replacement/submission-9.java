class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0, res = 0, maxFreq = 0;
        HashMap<Character, Integer> freqMap = new HashMap<>();
        char[] arr = s.toCharArray();

        if (s.isEmpty())return 0;

        for (int right = 0; right < s.length(); right++) {

            freqMap.put(arr[right], freqMap.getOrDefault(arr[right], 0) + 1);
            maxFreq = Math.max(maxFreq, freqMap.get(arr[right]));

            while ((right - left + 1) - maxFreq > k) {
                freqMap.put(arr[left], freqMap.getOrDefault(arr[left],0) - 1);
                left++;
            }
            res = Math.max(res, right-left+1);
        }
        return res;
    }
}

// windowlen - len(maxfreq) > k
//left ++