class Solution {
    public int searchInsert(int[] nums, int target) {
        boolean found = false;
        int i=0;
        for(i=0;i<nums.length;i++){
            if(nums[i] == target ){
                found = true;
                break;
            }
            else if(nums[i] > target){
                found = false;
                break;
            }
            else{
                found = false;
            }
        }
        if(found){
            return i;
        }
        else if(found == false && i<nums.length){
            return i;
        }
        else{
            return nums.length;
        }
        
    }
}