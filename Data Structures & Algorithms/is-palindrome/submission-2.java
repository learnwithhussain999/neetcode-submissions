class Solution {
    public boolean isPalindrome(String s) {
        if(s ==null){
            return false;
        }
        String str = s.replaceAll("[^a-zA-Z0-9]", "")
                      .toLowerCase();
        char[] ch=str.toCharArray();
        char[] ch1=new char[ch.length];
        int index=0;
        for(int i=ch.length-1;i>=0;i--){
            ch1[i]=ch[index];
            index++;
        }

        
        return new String(ch).equals(new String(ch1));
        
    }
}
