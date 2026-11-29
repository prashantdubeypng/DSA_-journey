import java.util.HashMap;

class Solution {
    public int majorityElement(int[] nums) {

        HashMap<Integer, Integer> set = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            if (set.containsKey(nums[i])) {
                int key = nums[i];

                set.put(key, set.get(key) + 1);

                if (set.get(key) > nums.length / 2) {
                    return key;
                }
            } 
            else {
                set.put(nums[i], 1);

                if (1 > nums.length / 2) {
                    return nums[i];
                }
            }
        }

        return -1;
    }
}