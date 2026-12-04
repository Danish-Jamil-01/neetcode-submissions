class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> s = new HashSet<>();
        for(int ch : nums)
        if(!s.add(ch))
        return true;
        return false;
    }
}