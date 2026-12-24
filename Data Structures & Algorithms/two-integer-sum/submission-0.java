class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> mapS = new HashMap<>();
        List<Integer> indexes = new ArrayList<Integer>();

        for (int i = 0; i < nums.length; i++) {

            int otherValue = target - nums[i];
            if(mapS.containsKey(otherValue)){
                int index1 = i;
                int index2 = mapS.get(otherValue);
                if(index1 < index2){
                    return new int[]{index1, index2};
                }
                return new int[]{index2, index1};
            }

            if(mapS.containsKey(nums[i]) == false ){
                mapS.put(nums[i],i);
            }
        }
        return new int[]{};
    }
}
