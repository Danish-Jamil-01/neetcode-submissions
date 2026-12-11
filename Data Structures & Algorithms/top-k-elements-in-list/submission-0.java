class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        List<Integer>[] bucket = new List[nums.length+1];
        Map<Integer, Integer> mp = new HashMap<>();

        for(int ch : nums)
        {
            mp.put(ch, mp.getOrDefault(ch, 0)+1);
        }

        mp.forEach((num, freq) -> {
            if(bucket[freq] == null)
            bucket[freq] = new ArrayList<>();

            bucket[freq].add(num);
        }
        );

        int[] ans = new int[k];
        int counter  = 0;


        for(int i = nums.length; i >= 0; i--)
        {
            if(bucket[i] != null)
            {
                for(int ch : bucket[i])
                {
                    ans[counter++] = ch;
                    if(counter == k)
                    return ans;
                }
                
            }
        }
        return ans;




    }
}
