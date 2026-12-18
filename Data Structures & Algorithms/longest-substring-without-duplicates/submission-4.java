class Solution {
    public int lengthOfLongestSubstring(String s) {

        if(s.length() == 0)
        return 0;
        
        int count = 1;

        for(int i = 0; i < s.length()-1; i++)
        {
            int c = 1;
            Set<Character> st = new HashSet<>();
            st.add(s.charAt(i));
            for(int j = i+1; j < s.length(); j++)
            {
                if(!st.add(s.charAt(j)))
                {
                    // i = j-1;
                    break;
                }
                else
                {
                    st.add(s.charAt(j));
                    c++;
                    count = Math.max(count,c);
                }

            }
        }
        return count;
    }
}
