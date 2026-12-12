class Solution {

    public String encode(List<String> strs) {
        String encoded_string = "";
        for(String s : strs)
        {
            encoded_string = encoded_string + s + "₹";
        }

        return encoded_string;
    }

    public List<String> decode(String str) {
        List<String> decoded_strs = new ArrayList<>();

        char[] chr = str.toCharArray();
        String s = "";
        for(char ch : chr)
        {
            if(ch != '₹')
            {
                s += ch;
            }
            else
            {
                decoded_strs.add(s);
                s="";
            }
        }
        return decoded_strs;
    }
}
