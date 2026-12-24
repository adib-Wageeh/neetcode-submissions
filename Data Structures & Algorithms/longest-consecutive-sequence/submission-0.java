class Solution {
    public int longestConsecutive(int[] nums) {
        int longest = 0;
        int currentCount = 0;
        Arrays.sort(nums);

        if(nums.length > 0){
            longest = 1;
            currentCount = 1;
        }

        for(int i = 1 ; i< nums.length; i++){
            if(nums[i] == nums[i-1]) continue;
            if(nums[i] -1 == nums[i-1]){
                currentCount += 1;
                if(currentCount > longest){
                    longest = currentCount;
                }
            }else{
                System.out.println(nums[i] + " " + longest);
                currentCount = 1;
            }
        }
        return longest;
    }
}
