class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int sndMax = -1;

        for (int i = 0;i < s.length(); i++) {
            if (s.charAt(i) >= '0' && s.charAt(i) <= '9') {
                int n = s.charAt(i) - '0';
                if(max < n) {
                    sndMax = max;
                    max = n;
                }
                else if (max > n && sndMax < n) {
                    sndMax = n;
                }
            }
        }

        return sndMax;
    }
}