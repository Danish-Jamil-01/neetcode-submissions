class Solution {
    public int lengthOfLongestSubstring(String s) {

        if(s.length() == 0)
        return 0;

        else
        {
            int res = 1;
            int l = 0;
            int r = 0;
            Set<Character> st = new HashSet<>();

            while(r < s.length())
            {
                char ch = s.charAt(r);
                if(!st.add(ch))
                {
                    while(st.contains(ch))
                    {
                    st.remove(s.charAt(l));
                    l++;
                    }
                    st.add(ch);
                }
                
                res = Math.max(res, r-l+1);
                r++;
            }


            return res;
        }
        
    }
}
