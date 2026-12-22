class Solution {
    public boolean isValid(String s) {
        HashMap<Character,Character> map = new HashMap<>();
        Stack<Character> stack = new Stack<>();
        map.put('}','{');
        map.put(')','(');
        map.put(']','[');

        for(char c : s.toCharArray()){
            if(!map.containsKey(c)){
                stack.push(c);
            }
            else{
                if(stack.isEmpty() || stack.pop() != map.get(c))
                return false;
            }
        }

        return stack.isEmpty();
    }
}