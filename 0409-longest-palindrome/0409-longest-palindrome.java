class Solution {
    public int longestPalindrome(String s) {
        if(s.length() == 1) return 1;
        int[] arr = new int[128];

        for(int i=0; i<s.length(); i++) {
            arr[s.charAt(i)]++;
        }

        int sum = 0;

        for(int i=0; i<128; i++){
            sum += (arr[i] /2 ) * 2;
            arr[i] %= 2;
        }

        for(int i=0; i<128; i++) {
            if(arr[i] == 1) {
                return ++sum;
            }
        }

        return sum;
    }
}