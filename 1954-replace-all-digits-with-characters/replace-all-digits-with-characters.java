class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder str = new StringBuilder();
        
        for (int i = 0; i < n ; i++){
            char ch1 = s.charAt(i);
            if(Character.isDigit(ch1)){
                int num = Character.getNumericValue(ch1);
                char ch2 = (char)((int)s.charAt(i - 1) + num);
                str.append(ch2);
            }
            else{
                str.append(ch1);
            }
        }

        return str.toString();
    }
}