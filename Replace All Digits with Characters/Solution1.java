class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(char ch: s.toCharArray()) {
            if(Character.isAlphabetic(ch)) {
                sb.append(ch);
            } else {
                char prev = sb.charAt(sb.length()-1);
                sb.append((char)(prev + ch - '0'));
            }
        }

        return sb.toString();
    }
}
