import java.util.HashMap;
// for optimal approach need to use the boye bore algorithm
class Solution {
    public int majorityElement(int[] arr) {

        int can = 0;
        int count = 0;
        for(int i:arr){
            if (count ==0){
                can = i;
            }
            if (i == can){
                count++;
            }
            else{
                count --;
            }
        }
        // System.out.println(count);
        return can;
    }
}