class Solution {
    public long appealSum(String s) {
        int n = s.length();
        long result = 0;
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);
        for(int i=0;i<n;i++) {
            long left = i - lastSeen[s.charAt(i) - 'a'];
            long right = n - i;
            result += left * right;
            lastSeen[s.charAt(i) - 'a'] = i;
        }

        return result;
    }
}
