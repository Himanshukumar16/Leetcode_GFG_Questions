class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for (int i : nums) {
            set.add(i);
        }

        for (int i : set) {
            if (!set.contains(reverseNumber(i))) return i;
        }

        return -1;
    }

    int reverseNumber(int n) {
        int num = 0;

        while (n > 0) {
            num = (num * 10) + (n % 10);
            n = n / 10;
        }
        
        return num;
    }
}