class Solution {
    public String largestOddNumber(String num) {
        int right = num.length() - 1;

        while (right >= 0) {
            int digit = num.charAt(right) - '0';

            if (num.charAt(right) % 2 != 0) {
                break;
            }
            right--;
        }
        if (right < 0) {
            return "";
        }
        int left = 0;
        while (left <= right && num.charAt(left) == 0) {
            left++;
        }
        return num.substring(left, right + 1);
    }
}