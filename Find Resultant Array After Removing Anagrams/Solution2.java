class Solution {
    public List<String> removeAnagrams(String[] words) {
        List<String> res = new ArrayList<>();
        int i = 0;
        int n = words.length;
        res.add(words[0]);
        while(i < n) {
            while(i < n && check(words[i], res.getLast())) {
                i++;
            }
            if(i >= n) {
                break;
            }
            res.add(words[i]);
            i++;
        }

        return res;
    }

    private boolean check(String s1, String s2) {
        int[] arr = new int[26];
        for(char ch: s1.toCharArray()) {
            arr[ch - 'a']++;
        }

        for(char ch: s2.toCharArray()) {
            arr[ch - 'a']--;
        }

        for(int ele: arr) {
            if(ele != 0) {
                return false;
            }
        }

        return true;
    }
}
