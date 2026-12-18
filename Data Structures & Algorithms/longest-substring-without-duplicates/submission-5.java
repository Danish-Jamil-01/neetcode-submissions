class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        if(s.length() == 0)
        return 0;

        else
        {
            int count = 1;
            List<Character> track = new ArrayList<>();

            for(int i = 0; i < s.length(); i++)
            {
                char ch = s.charAt(i);
                if(track.contains(ch))
                {
                    while(track.contains(ch))
                    track.remove(0);
                    track.add(ch);
                }
                else
                {
                    track.add(ch);
                }
                count = Math.max(count, track.size());
            }





            return count;
        }

    }
}
