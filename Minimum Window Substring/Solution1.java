class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) {
            return "";
        }

        HashMap<Character, Integer> map = new HashMap<>();
        for (char ch : t.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int i = 0;
        int j = 0;
        int start = 0;
        int n = s.length();
        int count = t.length();
        int minWin = Integer.MAX_VALUE;

        while (j < n) {
            char ch = s.charAt(j);
            if (map.containsKey(ch) && map.get(ch) > 0) {
                count--;
            }

            map.put(ch, map.getOrDefault(ch, 0) - 1);

            while (count == 0) {
                int currWin = j - i + 1;
                if (minWin > currWin) {
                    minWin = currWin;
                    start = i;
                }

                map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);

                if (map.get(s.charAt(i)) > 0) {
                    count++;
                }

                i++;
            }

            j++;
        }

        return minWin == Integer.MAX_VALUE ? "" : s.substring(start, start + minWin);
    }
}
