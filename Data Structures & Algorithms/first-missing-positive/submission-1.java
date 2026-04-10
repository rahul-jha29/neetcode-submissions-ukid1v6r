class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
int k = 1;
for (int i = 0; i < n; i++) {
    if (nums[i] == k) {
        k++;
        i = -1;
    }
}
        return k;
    }
}