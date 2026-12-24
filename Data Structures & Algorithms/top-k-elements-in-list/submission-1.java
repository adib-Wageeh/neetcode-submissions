class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> map = new HashMap<>();

        for(int i=0 ; i < nums.length ; i++){
            int item = nums[i];
            if(map.containsKey(item)){
                int count = map.get(item);
                map.put(item,count + 1);
            }else{
                map.put(item,1);
            }
        }

        return map.entrySet().stream()
                .sorted((a, b) -> b.getValue() - a.getValue())
                .limit(k)
                .mapToInt(Map.Entry::getKey)
                .toArray();
    }
}