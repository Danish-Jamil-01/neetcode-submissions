class Solution {
    public int findMin(int[] nums) {
        int min = Integer.MAX_VALUE;

        for(int ch : nums)
        if(ch < min)
        min = ch;

        return min;
        
    }
}
