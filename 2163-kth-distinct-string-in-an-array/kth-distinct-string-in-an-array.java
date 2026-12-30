class Solution {
    public String kthDistinct(String[] arr, int k) {

        HashMap<String, Integer> map = new HashMap<>();

        for (String s : arr) {
            map.put(s, map.getOrDefault(s, 0) + 1);
        }

        String ans = "";
        for (String a : arr) {
            if (map.get(a) == 1) {
                k--;
            }
            if (k == 0) {
                ans = a;
                break;
            }
        }
        return ans;
    }
}