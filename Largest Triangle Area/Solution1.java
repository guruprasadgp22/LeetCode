class Solution {
    public double largestTriangleArea(int[][] points) {
        int n = points.length;
        double maxArea = 0;

        for(int i = 0;i<n;i++) {
            for(int j=i+1;j<n;j++) {
                for(int k=j+1;k<n;k++) {
                    int x1 = points[i][0];
                    int y1 = points[i][1];

                    int x2 = points[j][0];
                    int y2 = points[j][1];

                    int x3 = points[k][0];
                    int y3 = points[k][1];

                    double a = (double)Math.hypot(x2 - x1, y2 - y1);
                    double b = (double)Math.hypot(x3 - x2, y3 - y2);
                    double c = (double)Math.hypot(x1 - x3, y1- y3);

                    double sp = (a + b + c) * 0.5;
                    double prod = sp * (sp - a) * (sp - b) * (sp - c);
                    double area = prod > 0? Math.sqrt(prod): 0;
                    maxArea = Math.max(maxArea, area);
                }
            }
        }

        return maxArea;
    }
}
