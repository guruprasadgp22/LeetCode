class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int n = s.length();

        for(String st: words) {
            for(char ch: st.toCharArray()) {
                if(i < n && ch == s.charAt(i)) {
                    i++;
                } else {
                    return false;
                }
            }

            if(i == n) {
                return true;
            }

            if(i >= n) {
                return false;
            } 
        }

        return false;
    }
}
