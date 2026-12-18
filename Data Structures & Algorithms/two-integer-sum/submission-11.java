class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap();

        // Init Map
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // LookUp Map
        for (int i = 0; i < nums.length; i++) {
            int x = target - nums[i];
            if (map.containsKey(x) && map.get(x) != i) {
                return new int[] {i, map.get(x)};
            }
        }
        return new int[0];
    }
}
