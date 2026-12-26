class Solution {
    public int characterReplacement(String s, int k) {
        // constant integer array with length 26 kind of map to capture frequency
        int[] freq=new int[26];
        // we need a start
        int left=0;

        // we need to capture max frequency
        int maxFreq=0;

        // we need to capture max window length
        int maxWindow=0;

        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'A']++;

            maxFreq=Math.max(maxFreq,freq[s.charAt(i)-'A']);

            int widndowLength=i-left+1;

            if(widndowLength-maxFreq>k){
                freq[s.charAt(left)-'A']--;
                left++;
            }
            widndowLength=i-left+1;
            maxWindow=Math.max(maxWindow,widndowLength);
        }
        return maxWindow;
    }
}
