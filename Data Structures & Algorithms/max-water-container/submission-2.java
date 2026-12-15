class Solution {
    public static int maxArea(int[] heights) {

        int maxVolume = Integer.MIN_VALUE;
        int left = 0;
        int right = heights.length - 1;

        while (left < right) {
            int currVol = Math.min(heights[left], heights[right]) * (right - left);
            maxVolume = Math.max(maxVolume, currVol);
            if (heights[left] < heights[right]) {
                left++;
            } else {
                right--;
            }
        }
        return maxVolume;
    }
}
