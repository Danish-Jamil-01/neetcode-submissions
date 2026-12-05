class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String, List<String>> mp = new HashMap<>();
        

        for(int i = 0; i<strs.length; i++)
        {
            char[] temp = strs[i].toCharArray();
            Arrays.sort(temp);
            String s = new String(temp);

            mp.put(s, new ArrayList<>());
        }

        for(int i = 0; i<strs.length; i++)
        {
            char[] temp = strs[i].toCharArray();
            Arrays.sort(temp);
            String s = new String(temp);

            mp.get(s).add(strs[i]);
    }

    return new ArrayList<>(mp.values());
}
}