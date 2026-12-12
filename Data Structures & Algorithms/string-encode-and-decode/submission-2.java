class Solution {

    public String encode(List<String> strs) {
        StringBuilder en = new StringBuilder("");
        for(String s : strs)
        {
            en.append(s.length()).append("#").append(s);
        }
        return en.toString();
    }

    public List<String> decode(String str) {
        List<String> de = new ArrayList<>();

        char[] cArr = str.toCharArray();
        String len = "";
        int size = 0;
        for(int ch = 0; ch < cArr.length;)
        {
            if(cArr[ch] != '#')
            {
            len += cArr[ch];
            ch++;
            continue;
            }
            size = Integer.parseInt(len);
            len="";
            String s = "";
            for(int i = ch+1; i < ch+1+size; i++)
            {
                s += cArr[i];
            }
            de.add(s);
            ch = ch + 1 + size;
        }
        return de;
    }
}
