class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(char ch: s.toCharArray()) {
            freq[ch - 'a']++;
        }

        int i = 25;
        int count = 0;
        Arrays.sort(freq);
        while(k > 0) {
            count += freq[i--];
            k--;
        }

        return s.length() - count;
    }
}
