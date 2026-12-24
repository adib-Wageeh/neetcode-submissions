class Solution {
    public int[] productExceptSelf(int[] nums) {
        List<Integer> output = new ArrayList<Integer>();
        int allMultipledExceptZero = 1;
        int countOfZeros = 0;
        if (nums.length == 0) return new int[0];

        for(int i = 0 ; i < nums.length; i++){
            if(nums[i] != 0){
                allMultipledExceptZero *= nums[i];
            }else{
                countOfZeros += 1;
            }
        }

        for(int i = 0 ; i < nums.length; i++){
            if(countOfZeros > 0){
                if(nums[i] != 0){
                    output.add(0);
                }else{
                    if(countOfZeros > 1){
                        output.add(0);
                    }else{
                        output.add(allMultipledExceptZero);
                    }
                }
            }else{
                int value = allMultipledExceptZero / nums[i];
                output.add(value);
            }
        }
        return output.stream().mapToInt(Integer::intValue).toArray();
    }
}  
