class Solution {
    public int findMin(int[] nums) {
        int low = 0;
        int n = nums.length - 1;
        int high = n;
        int ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] <= nums[n]) {
                ans = nums[mid];
                high = mid - 1;
            } else {
                low = mid + 1;
            }

        }
        return ans;
    }
}