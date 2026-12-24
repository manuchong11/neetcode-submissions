class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> ind = new HashMap<>();

        for (int i = 0; i < nums.length; i++){
            int num = nums[i];
            int diff = target - num;

            if(ind.containsKey(diff)){
                return new int[]{ind.get(diff), i};
            }

            ind.put(num,i);
        }
        return new int[] {};
    }
}
