class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];

        ans[0] = 1;

        int p = 1;

        for(int i = 0; i < n-1; i++)
        {
            p = p * nums[i];
            ans[i+1] = p;
        }

        p=1;
        for(int i = n-1; i > 0; i--)
        {
            p = p*nums[i];
            ans[i-1] = ans[i-1]*p;
        }

        return ans;
    }
}  
