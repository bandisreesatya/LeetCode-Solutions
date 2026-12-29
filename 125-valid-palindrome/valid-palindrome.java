class Solution {
    public boolean isPalindrome(String s) {
        int n = s.length();
        s = s.toLowerCase();
        StringBuilder str = new StringBuilder();
        int i = 0;
        int j = n - 1;
        while(i < j){
            char ch1 = s.charAt(i);
            char ch2 = s.charAt(j);
            if(Character.isLetterOrDigit(ch1) && Character.isLetterOrDigit(ch2)){
                if(ch1 != ch2){
                    return false;
                }
                i++;
                j--;
            }
            if(!Character.isLetterOrDigit(ch1)){
                i++;
            }
            if(!Character.isLetterOrDigit(ch2)){
                j--;
            }
        }
        return true;
    }
}