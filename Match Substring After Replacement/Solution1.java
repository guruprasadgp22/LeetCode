class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = sub.length();
        int m = s.length();
        HashMap<Character, HashSet<Character>> map = new HashMap<>();
        for(char[] x: mappings) {
            map.computeIfAbsent(x[0], k-> new HashSet<>()).add(x[1]);
        }

        for(int i=0;i<=m-n;i++) {
            boolean found = true;
            for(int j=0;j<n;j++) {
                char chS = s.charAt(i+j);
                char chSub = sub.charAt(j);
                if(chS == chSub) {
                    continue;
                } else {
                    if(!map.containsKey(chSub)) {
                        found = false;
                        break;
                    }

                    if(!map.get(chSub).contains(chS)) {
                        found = false;
                        break;
                    }
                }
            }

            if(found) {
                return true;
            }
        }

        return false;
    }
}
