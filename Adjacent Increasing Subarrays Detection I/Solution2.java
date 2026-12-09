class Solution {
    public boolean hasIncreasingSubarrays(List<Integer> nums, int k) {
        int n = nums.size();
        int i = 0;
        int currentRun = 1;
        int prevRun = 0;
        while (i < n) {
            while (i + 1 < n && nums.get(i) < nums.get(i + 1)) {
                i++;
                currentRun++;
            }

            if (currentRun >= 2 * k) {
                return true;
            }

            if (Math.min(currentRun, prevRun) >= k) {
                return true;
            }
            prevRun = currentRun;
            currentRun = 1;
            i++;
        }

        return false;
    }
}
