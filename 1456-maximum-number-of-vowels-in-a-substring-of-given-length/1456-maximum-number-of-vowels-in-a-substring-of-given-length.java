class Solution {
    public int maxVowels(String s, int k) {
        int low = 0 ;
        int maxlength = 0;
        int curr = 0;
        for(int high = 0 ; high< s.length() ; high++){
            if(s.charAt(high)=='a' || s.charAt(high) == 'i' || s.charAt(high) == 'e' || s.charAt(high) == 'o' || s.charAt(high) == 'u'){
                curr++;
            }
            if(high >= k){
                if(s.charAt(low)=='a' || s.charAt(low) == 'i' || s.charAt(low) == 'e' || s.charAt(low) == 'o' || s.charAt(low) == 'u'){
                curr--;
            }
            low++;
        }
        maxlength = Math.max(maxlength,curr);
    }
    return maxlength;
}
}