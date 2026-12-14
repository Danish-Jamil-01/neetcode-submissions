class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();

        int n = nums.length;

        Arrays.sort(nums);

        for (int i = 0; i < n - 2; i++) {
            int l = i + 1;
            int r = n - 1;
            if(i > 0 && nums[i] == nums[i-1])
            continue;

            while (l < r) {
                if (nums[i] + nums[l] + nums[r] == 0
                    && !ans.contains(List.of(nums[i], nums[l], nums[r]))) {
                    ans.add(List.of(nums[i], nums[l], nums[r]));
                    l++;
                    r--;
                } else if (nums[i] + nums[l] + nums[r] > 0)
                    r--;
                else
                    l++;
            }
        }

        return ans;
    }
}