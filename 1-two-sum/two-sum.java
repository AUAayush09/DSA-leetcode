class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        Map<Integer, Integer> m = new HashMap<>();

        for(int i =0; i <nums.length; i++){
            int compliment = target - nums[i];
            int index = m.getOrDefault(compliment, -1);
            if(index >= 0){
                return new int[]{i, m.get(compliment)};
            }
            m.put(nums[i], i);
        }
        throw new RuntimeException("element not found");

    }
}