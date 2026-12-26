class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer, Boolean> map = new HashMap<>();
        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < bulbs.size(); i++) {
            int num = bulbs.get(i);
            map.put(num, !map.getOrDefault(num, false));
        }
        for (int num : map.keySet()) {
            if (map.get(num)) {
                list.add(num);
            }
        }
        Collections.sort(list);
        return list;
    }
}