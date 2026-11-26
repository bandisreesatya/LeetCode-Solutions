class Solution {
    public boolean canAliceWin(int n) {
        //int n = n - 10;
        int c = 10;

        while(true){

            if (c > n){
                return c % 2 != 0;
            }

            n -= c;
            c--;
        }

        //return false;
    }
}