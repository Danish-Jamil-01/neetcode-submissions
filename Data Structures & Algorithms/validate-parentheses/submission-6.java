class Solution {
    public boolean isValid(String s) {

        List<Character> stack = new LinkedList<>();

        if(s.length() == 1)
        return false;


        for(int i = 0; i < s.length();i++)
        {
            char ch  = s.charAt(i);
            if(ch == '(' || ch == '{' || ch == '[')
                stack.add(ch);

            


            else if((ch == ')' && (stack.size() >= 1 && stack.getLast() == '('))|| (ch == '}' && (stack.size() >= 1 && stack.getLast() == '{')) || (ch == ']' && (stack.size() >= 1 && stack.getLast() == '[')))
            stack.removeLast();

            else
            return false;

        }

        if(stack.size() != 0)
        return false;
        else
        return true;
        
    }
}
