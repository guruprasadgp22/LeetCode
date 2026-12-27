import java.util.*;
class Solution {
    public int minimumPairRemoval(int[] nums) {
        Vector<Integer> arr = new Vector<>();
        for(int ele: nums) {
            arr.add(ele);
        }
        int op = 0;
        while(!sorted(arr)) {
            int index = minPairSum(arr);
            arr.set(index, arr.get(index) + arr.get(index+1));
            arr.remove(index+1);
            op++;
        }

        return op;
    }

    private boolean sorted(Vector<Integer> arr) {
        for(int i=0;i<arr.size()-1;i++) {
            if(arr.get(i+1) < arr.get(i)) {
                return false;
            }
        }

        return true;
    }

    private int minPairSum(Vector<Integer> arr) {
        int index = -1;
        int minSum = Integer.MAX_VALUE;
        for(int i=0;i<arr.size()-1;i++) {
            if(minSum > arr.get(i) + arr.get(i+1)) {
                minSum = arr.get(i) + arr.get(i+1);
                index = i;
            }
        }
        return index;
    }
}
