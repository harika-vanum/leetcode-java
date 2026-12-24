class Solution {
    public boolean isHappy(int n) {
        Set<Integer> set = new HashSet<>();

        while(n!=1 && !set.contains(n)){
            set.add(n);
            n = getSumOfSquares(n);

        }

        return n == 1;
    }

    public int getSumOfSquares(int n){
        int res =0;
        while(n > 0){
            int digit = n% 10;
            res += digit * digit;
            n /= 10;
        }

        return res;
    }
}