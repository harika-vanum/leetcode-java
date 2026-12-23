class Solution {
    public String decodeString(String s) {
        StringBuilder res = new StringBuilder();
        Deque<Integer> countStack = new ArrayDeque<>();
        Deque<StringBuilder> stringStack = new ArrayDeque<>();

        int k =0;

        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                k = k*10 + (ch - '0');
            }
            else if(ch == '['){
                   countStack.push(k);
                   stringStack.push(res);

                   res = new StringBuilder();
                   k=0;
            }
            else if(ch == ']'){
                int repeatTimes = countStack.pop();
                StringBuilder decodedStr = stringStack.pop();

                for(int i=0; i< repeatTimes; i++){
                    decodedStr.append(res);
                }
                res = decodedStr;
            }
            else{
                res.append(ch);
            }
        }
        return res.toString();
    }
}