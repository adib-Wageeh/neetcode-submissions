class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            List<List<Integer>> pairs = twoSum(nums, i + 1, -nums[i]);
            for (List<Integer> pair : pairs) {
                result.add(List.of(nums[i], pair.get(0), pair.get(1)));
            }
        }
        return result;
    }

    public List<List<Integer>> twoSum(int[] nums, int start, int target) {
        List<List<Integer>> result = new ArrayList<>();
        int s = start, e = nums.length - 1;

        while (s < e) {
            int sum = nums[s] + nums[e];

            if (sum > target) {
                e--;
            } else if (sum < target) {
                s++;
            } else {
                result.add(List.of(nums[s], nums[e]));
                s++;
                e--;
                while (s < e && nums[s] == nums[s - 1]) s++;
                while (s < e && nums[e] == nums[e + 1]) e--;
            }
        }
        return result;
    }
}
