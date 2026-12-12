class Solution {
    public int longestConsecutive(int[] nums) {
       Set<Integer> s = new TreeSet<>();
       for (int num : nums)
        s.add(num);
       List<Integer> arr = new ArrayList<>(s);
       System.out.println(arr);

       if(nums.length == 0)
       return 0;

       int n = 1;
       int mx = 1;

       for(int i = 1; i < arr.size(); i++)
       {
        if(arr.get(i-1)+1 == arr.get(i))
        n++;
        else
        {
            mx = Math.max(mx,n);
            n=1;
        }
       } 
       mx = Math.max(mx,n);
       return mx;
    }

}
