class Solution {
    public String minWindow(String s, String t) {
        if (t.length() == 0)
            return "";

        Map<Character, Integer> countT = new HashMap<>();
        Map<Character, Integer> window = new HashMap<>();

        for (char ch : t.toCharArray()) countT.put(ch, countT.getOrDefault(ch, 0) + 1);

        int have = 0;
        int need = countT.size();

        int l = 0;

        int resStart = -1;
        int resLen = Integer.MAX_VALUE;

        for (int r = 0; r < s.length(); r++) {
            char ch = s.charAt(r);
            window.put(ch, window.getOrDefault(ch, 0) + 1);

            if (countT.containsKey(ch) && window.get(ch).equals(countT.get(ch)))
                have += 1;

            while (have == need) {
                if ((r - l + 1) < resLen) {
                    resStart = l;
                    resLen = r - l + 1;
                }
                window.put(s.charAt(l), window.getOrDefault(s.charAt(l), 0) - 1);
                if (countT.containsKey(s.charAt(l))
                    && (window.get(s.charAt(l)) < countT.get(s.charAt(l))))
                    have -= 1;
                l++;
            }
        }

        return resStart == -1 ? "" : s.substring(resStart, resStart + resLen);
    }
}
