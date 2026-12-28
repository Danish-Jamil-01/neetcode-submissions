class Solution {
    public int longestConsecutive(int[] nums) {

        if(nums.length == 0)
        return 0;
        Map<Integer,Integer> mp = new HashMap<>();
        
        for(int ch : nums)
        mp.put(ch, 0);

        int max = 0;
        

        for(int i : mp.keySet())
        {
            if(mp.containsKey(i-1))
            continue;
            int n = 1;
            i++;
            while(mp.containsKey(i++))
            n++;
            max = Math.max(max, n);
        }

        return max;


    }
}
