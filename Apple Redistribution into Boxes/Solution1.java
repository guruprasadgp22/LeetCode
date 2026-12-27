class Solution {
    public int minimumBoxes(int[] apple, int[] capacity) {
        int totalApples = 0;
        for(int ele: apple) {
            totalApples += ele;
        }

        int count = 0;
        Arrays.sort(capacity);
        for(int i=capacity.length-1;i>=0;i--) {
            totalApples -= capacity[i];
            count++;
            if(totalApples <= 0) {
                break;
            }
        }

        return count;
    }
}
