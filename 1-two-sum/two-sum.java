class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        Map<Integer, Integer> m = new HashMap<>();

        for(int i =0; i <nums.length; i++){
            int complement = target - nums[i];
            int index = m.getOrDefault(complement, -1);
            if(index >= 0) {
                return new int[]{index, i};
            }
            m.put(nums[i], i);
        }
        throw new RuntimeException("element not found");

    }
}