class Solution {
    public int evalRPN(String[] tokens) {
       Stack<Integer> stack = new Stack<Integer>();

       for(String token : tokens){
        switch(token){
            case "+" : stack.push(stack.pop() + stack.pop());
                       break;
            
            case "-" : int rightSub = stack.pop();
                       int leftSub = stack.pop();
                       stack.push(leftSub - rightSub);
                       break;
            
            case "*" : stack.push(stack.pop() * stack.pop());
                        break;
            
            case "/" : int rightDiv = stack.pop();
                       int leftDiv = stack.pop();
                       stack.push(leftDiv/rightDiv);
                       break;
            default : stack.push(Integer.parseInt(token));
        }
       } 
       return stack.pop();
    }
}