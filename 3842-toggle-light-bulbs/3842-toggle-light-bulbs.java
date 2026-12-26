class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i : bulbs) {
            map.put(i, map.getOrDefault(i,0) + 1);
        }

        List<Integer> lst = new ArrayList<>();

        for (int i : map.keySet()) {
            if (map.get(i) % 2 != 0) {
                lst.add(i);
            }
        }

        Collections.sort(lst);

        return lst;
    }
}