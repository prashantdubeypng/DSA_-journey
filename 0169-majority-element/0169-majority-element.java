import java.util.HashMap;
// for optimal approach need to use the boye bore algorithm
class Solution {
    public int majorityElement(int[] arr) {

        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i:arr){
            map.put(i,map.getOrDefault(i,0)+1);
            int key = map.get(i);
            if (key> arr.length/2){
                return i;
            }
        }
        return -1;
    }
}