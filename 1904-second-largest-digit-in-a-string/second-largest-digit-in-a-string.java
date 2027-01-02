class Solution {
    public int secondHighest(String s) {

        int max = -1;
        int ans = -1;
        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) {
                if (s.charAt(i) - '0' > max) {
                    ans = max;
                    max = s.charAt(i) - '0';
                } else if (s.charAt(i) - '0'<max && s.charAt(i) - '0' > ans) {
                    ans = s.charAt(i) - '0';
                }
            }
        }

        return ans;
    }
}