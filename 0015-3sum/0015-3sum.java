class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
     Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        for (int a = 0; a < nums.length - 2 && nums[a] <= 0; a++) {
            if (a > 0 && nums[a] == nums[a - 1]) continue;
            int lo = a + 1, hi = nums.length - 1;
            while (lo < hi) {
                int s = nums[a] + nums[lo] + nums[hi];
                if (s < 0) lo++;
                else if (s > 0) hi--;
                else {
                    ans.add(List.of(nums[a], nums[lo++], nums[hi--]));
                    while (lo < hi && nums[lo] == nums[lo - 1]) lo++;
                    while (lo < hi && nums[hi] == nums[hi + 1]) hi--;
                }
            }
        }
        return ans;   
    }
}