class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Collections.sort(bulbs);
        int i = 0;
        int n = bulbs.size();
        List<Integer> res = new ArrayList<>();
        while(i < n) {
            int count = 0;
            int bulb = bulbs.get(i);
            while(i < n && bulb == bulbs.get(i)) {
                i++;
                count++;
            }

            if(count % 2 == 1) {
                res.add(bulb);
            }
        }
        Collections.sort(res);
        return res;
    }
}
