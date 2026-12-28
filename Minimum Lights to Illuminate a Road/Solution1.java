class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] prefix = new int[n];
        for (int i = 0; i < n; i++) {
            if (lights[i] != 0) {
                int idx = Math.max(0, i - lights[i]);
                prefix[idx] += 1;
                idx = Math.min(n - 1, i + lights[i]);
                if (idx + 1 < n) {
                    prefix[idx + 1] -=1;
                }
            }
        }

        int count = 0;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += prefix[i];

            if (sum == 0) {
                count++;
                sum += 1;
                int idx = Math.min(i + 2, n - 1);
                if (idx + 1 < n) {
                    prefix[idx + 1] -= 1;
                }
            }
        }

        return count;
    }
}
