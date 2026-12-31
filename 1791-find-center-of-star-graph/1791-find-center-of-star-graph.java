class Solution {
    public int findCenter(int[][] edges) {
        Map<Integer,Integer> map = new HashMap<>();

        for (int[] row : edges) {
            for (int i = 0; i < 2; i++) {
                map.put(row[i], map.getOrDefault(row[i],0)+1);
            }
        }

        for (int i : map.keySet()) {
            if (map.get(i) == edges.length) {
                return i;
            }
        }

        return 0;
    }
}