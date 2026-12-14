class Solution {
    public void sortColors(int[] nums) {
        int zero_count = 0;
        int ones_count = 0;
        int twos_count = 0;
        int size = nums.length;
        for(int i = 0; i<size;i++){
            if(nums[i] == 0){
                zero_count++;
            }
            else if(nums[i]==1){
                ones_count ++;
            }
            else{
                twos_count++;
            }
        }
        for(int i = 0;i<size;i++){
            if(zero_count>0){
                nums[i] = 0;
                zero_count--;
            }
            else if(ones_count>0){
                nums[i] =1;
                ones_count--;
            }
            else{
                nums[i] = 2;
                twos_count--;
            }
        }
    }
}