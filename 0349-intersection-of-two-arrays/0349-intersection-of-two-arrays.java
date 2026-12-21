class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set = new HashSet<>();
        for(int num : nums1){
            set.add(num);
        }

        List<Integer> resultList = new ArrayList<>();
        for(int num : nums2){
            if(set.remove(num)){
                resultList.add(num);
            }
        }

        int[] res = new int[resultList.size()];
        for(int i=0;i< resultList.size(); i++){
            res[i] = resultList.get(i);
        }

        return res;

        
    }
}