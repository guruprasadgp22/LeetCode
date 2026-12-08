class Solution {
    public List<String> removeAnagrams(String[] words) {
        List<String> res = new ArrayList<>();
        int i = 0;
        int n = words.length;

        while(i < n) {
            String s = check(words, i);
            int start = i;

            while(i+1 < n && s.equals(check(words, i+1))) {
                i++;
            }
            res.add(words[start]);
            i++;
        }

        return res;
    }

    private String check(String[] words, int i) {
        char[] arr = words[i].toCharArray();
        Arrays.sort(arr);
        return new String(arr);
    }
}
