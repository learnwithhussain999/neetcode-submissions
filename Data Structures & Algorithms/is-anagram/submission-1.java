class Solution {
    public boolean isAnagram(String s, String t) {
        // char[] ch1=s.toCharArray();
        // Arrays.sort(ch1);
        // String s1=new String(ch1);
        // char[] ch2=t.toCharArray();
        // Arrays.sort(ch2);
        // String s2=new String(ch2);
        // return s1.equals(s2);

        if(s.length() != t.length()){
            return false;
        }

        int[] ch=new int[26];

        for(int i=0;i<s.length();i++){
            ch[s.charAt(i)-'a']++;
            ch[t.charAt(i)-'a']--;
        }
        for(int i:ch){
            if(i!=0){
                return false;
            }
        }
        return true;
    }
}
