class Solution {
    private static List<Integer> TwoOfMajority(int[] arr){
        int count1 = 0;
        int can1 = 0;
        int count2 = 0;
        int can2 = 0;
        List<Integer> list = new ArrayList<>();
        for(int i= 0; i<arr.length;i++){
            if(can1 == arr[i]){
                count1++;
            }
            else if(can2 == arr[i]){
                count2++;
            }
            else if(count1 == 0 && arr[i] != can2){
                can1 = arr[i];
                count1 = 1;
            }
            else if(count2 == 0&&arr[i]!=can1){
                can2 = arr[i];
                count2 = 1;
            }

            else{
                count1--;
                count2--;
            }
        }
        list.add(can1);
        list.add(can2);
        return list;
    }
    private static List<Integer> verify(List<Integer> list,int[] arr){
        List<Integer> list1 = new ArrayList<>();
        int count1 = 0;
        int count2 = 0;
        int can1 = list.get(0);
        int can2 = list.get(1);
        for(int i:arr){
            if(i==can1){
                count1++;
            }
            if(i==can2){
                count2++;
            }
        }
        if(count1>arr.length/3 && !list1.contains(can1)){
            list1.add(can1);
        }
        if(count2>arr.length/3 && !list1.contains(can2)){
            list1.add(can2);
        }
        return list1;
    }
    public List<Integer> majorityElement(int[] arr) {
        List<Integer> list = TwoOfMajority(arr);
        // System.out.println(list);
        // System.out.println("optimal majority solution");
        List<Integer> ansTwo = verify(list,arr);
        // System.out.println(ansTwo);
        return ansTwo;
    }
}