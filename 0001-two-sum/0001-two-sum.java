    import java.util.*;
    class Solution {
        public int[] twoSum(int[] nums, int target) {
            
            int compliment;
            HashMap<Integer,Integer> set=new HashMap<>();
            for(int i=0;i<nums.length;i++){
                compliment=target-nums[i];
                if(set.containsKey(compliment)){
                    return new int[]{i,set.get(compliment)};
                }
                else{
                    set.put(nums[i],i);
                }
            }

            
    
            return new int[]{ };
            }
    }