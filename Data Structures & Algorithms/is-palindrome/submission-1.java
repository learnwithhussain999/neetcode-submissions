class Solution {
    public boolean isPalindrome(String s) {
        if(s ==null){
            return false;
        }
        String str = s.replaceAll("[^a-zA-Z0-9]", "")
                      .toLowerCase();
        char[] chs=str.toCharArray();
        char[] chs1=new char[chs.length];
        int index=0;
        for(int i=chs.length-1;i>=0;i--){
            chs1[index++]=chs[i];
        }        
        
        return new String(chs).equals(new String(chs1));
        
    }
}
