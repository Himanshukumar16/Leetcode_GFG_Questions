class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List <Integer> answer = new ArrayList<>();

        boolean[] arr = new boolean[101];
        for (int i = 0; i < bulbs.size(); i++) {
            int ind = bulbs.get(i);
            arr[ind] = !arr[ind];
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i]) answer.add(i);
        }

        return answer;
    }
}