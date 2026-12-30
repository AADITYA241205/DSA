class Solution {

    public void helper(List<String> ans, String s, String a, int i) {

        if (a.length() == s.length()) {
            ans.add(a);
            return;
        }
        if (Character.isDigit(s.charAt(i))) {
            helper(ans, s, a + s.charAt(i), i + 1);
        } else {
            helper(ans, s, a + Character.toLowerCase(s.charAt(i)), i + 1);
            helper(ans, s, a + Character.toUpperCase(s.charAt(i)), i + 1);
        }

    }

    public List<String> letterCasePermutation(String s) {

        List<String> ans = new ArrayList<>();
        helper(ans, s, "", 0);
        return ans;
    }
}