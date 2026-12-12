class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        String rev = "";
        String ori = "";

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                ori += ch;
            }
        }

        for(int i=ori.length()-1;i>=0;i--){
            rev += ori.charAt(i);
        }
        if(ori.equals(rev)){
            return true;
        }
        return false;
    }
}
