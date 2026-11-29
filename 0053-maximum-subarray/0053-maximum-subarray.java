class Solution {
    // first one is the brutal approaach where we will search for all th possible subarray.
    private static int SumArray(int[] arr){
        int sum = 0;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i< arr.length; i++){
            sum += arr[i];
            max = Math.max(max,sum);
            if(sum<0){
                sum = 0;
            }
        }
        return max;
    }
    public int maxSubArray(int[] array) {
        int maxAnswer = SumArray(array);
    return maxAnswer;
    }
}