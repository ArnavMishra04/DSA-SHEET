class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }
        int ini = x;
        int rem;
        int rev = 0;
        while (x > 0) {
            rem = x % 10;
            x = x/10;
            rev = rev*10 + rem;
        }
        return ini == rev;
    }
}