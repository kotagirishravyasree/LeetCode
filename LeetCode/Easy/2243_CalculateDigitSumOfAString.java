/**
 * Problem Link : https://leetcode.com/problems/calculate-digit-sum-of-a-string/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */


class Solution {
    public String digitSum(String s, int k) {
        StringBuilder sb = new StringBuilder(s);

        while (sb.length() > k) {
            StringBuilder newString = new StringBuilder();

            for (int i = 0; i < sb.length(); i += k) {
                int sum = 0;

                for (int j = i; j < Math.min(i + k, sb.length()); j++) {
                    sum += sb.charAt(j) - '0';
                }

                newString.append(sum);
            }

            sb = new StringBuilder(newString);
        }

        return sb.toString();
    }
}

