class Solution {
    public int maxArea(int[] heights) {
      int len = heights.length;
      int max = 0;
      int left = 0;
      int right = len-1;

      while(left<right){

          int curr = (right-left) * (Math.min(heights[left], heights[right]));
          max = Math.max(curr, max);

          if(heights[left] > heights[right])
              right--;
          else if (heights[left] < heights[right])
              left++;
          else {
              left++;
              right--;
          }
      }

      return max;
    }
}