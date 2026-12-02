class Solution {
    public int areaOfMaxDiagonal(int[][] dimensions) {
        int maxArea = 0;
        int max = 0;
        for(int[] x: dimensions) {
            int area = x[0] * x[0] + x[1] * x[1];
            if(area == maxArea) {
                max = Math.max(x[0]*x[1], max);
            }
            if(area > maxArea) {
                maxArea = area;
                max = x[0] * x[1];
            }
        }

        return max;
    }
}
