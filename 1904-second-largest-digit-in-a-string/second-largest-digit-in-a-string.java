class Solution {
    public int secondHighest(String s) {

        HashSet<Integer> set = new HashSet<>();
        for(int i = 0 ; i<s.length() ; i++){
            if(Character.isDigit(s.charAt(i))){
                set.add(s.charAt(i)-'0');
            }
        }

        int max = 0;
        int ans = -1;
        if(set.size()<2)return -1;
        for(int i : set){
            if(i>max){
                ans = max;
                max = i;
            }
            else if(i>ans){
                ans = i;
            }
        }
        return ans;       
    }
}