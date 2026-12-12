class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] l = new int[n];
        int[] r = new int[n];
        int[] ans = new int[n];

        l[0] = 1;
        r[n-1] = 1;

        int p = 1;

        for(int i = 0; i < n-1; i++)
        {
            p = p * nums[i];
            l[i+1] = p;
        }

        p=1;
        for(int i = n-1; i > 0; i--)
        {
            p = p*nums[i];
            r[i-1] = p;
        }
        
        for(int i = 0; i < n; i++)
        {
            ans[i] = l[i]*r[i];
        }

        return ans;
    }
}  
