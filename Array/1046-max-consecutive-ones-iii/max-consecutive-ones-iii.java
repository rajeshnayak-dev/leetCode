class Solution {
    public int longestOnes(int[] nums, int k) {
        int left = 0, right = 0, zeros = 0, max = 0;

        while(right < nums.length){
            if(nums[right] == 0){
                zeros++;
            }

            while(zeros > k){
                if(nums[left] == 0){
                    zeros--;
                }
                left++;
            }

            int cnt = right - left + 1;
            max = Math.max(max, cnt);

            right++;
        }

        return max;
    }
}