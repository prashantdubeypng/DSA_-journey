class Solution {
    public List<Integer> majorityElement(int[] arr) {
        HashMap<Integer,Integer> map = new HashMap<>();
        List<Integer> ans = new ArrayList<>();
        for(int i:arr){
            map.put(i,map.getOrDefault(i,0)+1);
            int key = map.get(i);
            if (key> arr.length/3 && !ans.contains(i)){
                ans.add(i);
            }
        }
        return ans;
    }
}