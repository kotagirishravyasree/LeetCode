/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/extract-the-integers4428/1
 * Platform     : GFG
 * Difficulty   : Basic
 */


class Solution {
    public List<String> extractInt(String s) {
        List<String> list = new ArrayList<>();
        StringBuilder num = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                num.append(ch);
            } else if (num.length() > 0) {
                list.add(num.toString());
                num.setLength(0);
            }
        }

        if (num.length() > 0) {
            list.add(num.toString());
        }

        return list;
    }
}
