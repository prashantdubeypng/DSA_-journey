class Solution {
    public int maxProduct(int[] arr) {
        int maxproduct = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++){
            int product = 1;
            for(int j = i; j < arr.length; j++){
               product *= arr[j];
               maxproduct = Math.max(product,maxproduct);
            }
        }
        return maxproduct;
    }
}