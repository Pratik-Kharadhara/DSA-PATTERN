import java.util.HashMap;
class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> keyIndex = new HashMap<>();
        
        for(int i =0 ;i<nums.length ;i++){
            int compliment = target - nums[i];
            if(keyIndex.containsKey(compliment)){
                return new int[] {keyIndex.get(compliment),i};
            }
            keyIndex.put(nums[i],i);
        }
    return new int[] {};

    }
}