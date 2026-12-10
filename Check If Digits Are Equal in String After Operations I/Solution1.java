class Solution {
    public boolean hasSameDigits(String s) {
        while(s.length() > 2) {
            String str = "";
            for(int i=0;i<s.length()-1;i++) {
                int first = s.charAt(i) - '0';
                int second = s.charAt(i+1) - '0';
                int rem = (first + second)%10;
                str += rem;
            }

            s = str;
        }

        return s.charAt(0) == s.charAt(1);
    }
}
