class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> ht=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(ht.getOrDefault(target-nums[i],-1)!=-1)
                return new int[]{ht.get(target-nums[i]),i};
            else 
                ht.put(nums[i],i);
        }
        return new int[]{-1,-1};
    }
}