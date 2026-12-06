class Solution {
    public int canBeTypedWords(String text, String brokenLetters) {
        HashSet<Character> set = new HashSet<>();
        for(char ch: brokenLetters.toCharArray()) {
            set.add(ch);
        }

        int count = 0;
        String[] arr = text.split(" ");
        for(String s: arr) {
            boolean isValid = true;

            for(char ch: s.toCharArray()) {
                if(set.contains(ch)) {
                    isValid = false;
                    break;
                }
            }

            if(isValid) {
                count++;
            }
        }

        return count;
    }
}
