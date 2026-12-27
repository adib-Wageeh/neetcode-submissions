class Solution {
    public int search(int[] nums, int target) {
        int l = 0, r = nums.length - 1;

        while (l <= r) {
            int mid = l + (r - l) / 2;

            if(nums[mid] == target){
                return mid;
            }else if(mid == l){
                l = mid+1;
            }else if(mid == r){
                r = mid-1;
            }
            else if( nums[mid] > nums[l] ){ // mid is larger than all on left
                if(target < nums[l] || target > nums[mid]){
                    l = mid+1;
                }else{
                    r = mid-1;
                }
            }else{
                if(target > nums[r] || target < nums[mid]){
                    r = mid-1;
                }else{
                    l = mid+1;
                }
            }
        }
        return -1;
    }
}
