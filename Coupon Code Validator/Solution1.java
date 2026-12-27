class Pair {
    int idx;
    String code;
    Pair(int idx, String code) {
        this.idx = idx;
        this.code = code;
    }
}

class Solution {
    public List<String> validateCoupons(String[] code, String[] businessLine, boolean[] isActive) {
        int n = code.length;

        HashMap<String, Integer> map = new HashMap<>();
        map.put("electronics", 0);
        map.put("grocery", 1);
        map.put("pharmacy", 2);
        map.put("restaurant", 3);
        List<Pair> list = new ArrayList<>();
        
        for(int i=0;i<n;i++) {
            if(!isValidCode(code[i])){
                continue;
            }

            if(!map.containsKey(businessLine[i])) {
                continue;
            }

            if(!isActive[i]) {
                continue;
            }

            int idx = map.get(businessLine[i]);
            list.add(new Pair(idx, code[i]));
        }

        list.sort((a, b)-> {
            if(a.idx == b.idx) {
                return a.code.compareTo(b.code);
            }

            return Integer.compare(a.idx, b.idx);
        });

        List<String> res = new ArrayList<>();
        for(Pair temp: list) {
            res.add(temp.code);
        }

        return res;
    }

    private boolean isValidCode(String code) {
        if(code.isEmpty()) {
            return false;
        }

        for(char ch: code.toCharArray()) {
            if(Character.isLetterOrDigit(ch) || ch == '_') {
                continue;
            } else {
                return false;
            }
        }

        return true;
    }
}
