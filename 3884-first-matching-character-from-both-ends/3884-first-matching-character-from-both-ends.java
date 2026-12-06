class Solution {
    public int firstMatchingIndex(String s) {
        char[] arr = s.toCharArray();
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] == arr[arr.length-i-1]){
                return i;
            }
        }
        return -1;
    }
}