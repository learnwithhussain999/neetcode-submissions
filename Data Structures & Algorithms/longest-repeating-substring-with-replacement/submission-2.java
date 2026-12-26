class Solution {
    public int characterReplacement(String s, int k) {
        // constant integer array with length 26 kind of map to capture frequency
        int[] freq=new int[26];
        // we need start
        int left=0;
        // keep track of maximum frequency
        int maxFreq=0;
        // keep track of maximum window
        int maxWindow=0;
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'A']++;
            // update max frequency
            maxFreq=Math.max(maxFreq,freq[s.charAt(i)-'A']);

            int windowLength=i-left+1;

            // identify number of operations required
            if(windowLength-maxFreq>k){
                freq[s.charAt(left)-'A']--;
                left++;
            }
            windowLength=i-left+1;
            maxWindow=Math.max(maxWindow,windowLength);
        }
        return maxWindow;
    }
}
