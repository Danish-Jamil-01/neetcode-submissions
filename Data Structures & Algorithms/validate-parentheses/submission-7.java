class Solution {
    public boolean isValid(String s) {

        List<Character> stack = new ArrayList<>();
        Map<Character, Character> closeToOpen = new HashMap<>();
        closeToOpen.put('}', '{');
        closeToOpen.put(')', '(');
        closeToOpen.put(']', '[');


        for(char ch : s.toCharArray())
        {
             if(stack.size() != 0 && closeToOpen.containsKey(ch))
             if(stack.getLast() == closeToOpen.get(ch))
             stack.removeLast();
             else
             return false;

             else
             stack.add(ch);
        }
        if(stack.size() != 0)
        return false;
        else
        return true;
    }
}
