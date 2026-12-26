class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int ele: bulbs) {
            map.put(ele, map.getOrDefault(ele, 0) + 1);
        }

        for(Map.Entry<Integer, Integer> entry: map.entrySet()) {
            if(entry.getValue() % 2 == 1) {
                res.add(entry.getKey());
            }
        }
        Collections.sort(res);
        return res;
    }
}
