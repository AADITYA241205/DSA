class Solution {
    public int characterReplacement(String s, int k) {

        int[] abc = new int[26];
        int i = 0;
        int j = 0;
        int ans = 0;
        while(j<=i && i<s.length()){
            int max = 0;
            abc[s.charAt(i)-'A']++;

            for(int l = 0 ; l<26 ; l++){
                max = Math.max(abc[l],max);
            }
            
            if((i-j+1)-max>k){
                abc[s.charAt(j)-'A']--;
                j++;
            }
            ans = Math.max(ans,i-j+1);
            i++;
        }
        
        return ans;
    }
}