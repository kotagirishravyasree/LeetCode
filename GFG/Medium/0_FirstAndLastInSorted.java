/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/first-and-last-occurrences-of-x3116/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    ArrayList<Integer> find(int arr[], int x) {

        ArrayList<Integer> list = new ArrayList<>();

        int low1 = 0, high1 = arr.length - 1;
        int low2 = 0, high2 = arr.length - 1;

        int ans1 = -1, ans2 = -1;

        while (low1 <= high1) {
            int mid = (low1 + high1) / 2;

            if (arr[mid] == x) {
                ans1 = mid;
                high1 = mid - 1;
            }
            else if (arr[mid] < x) {
                low1 = mid + 1;
            }
            else {
                high1 = mid - 1;
            }
        }

        while (low2 <= high2) {
            int mid = (low2 + high2) / 2;

            if (arr[mid] == x) {
                ans2 = mid;
                low2 = mid + 1;
            }
            else if (arr[mid] < x) {
                low2 = mid + 1;
            }
            else {
                high2 = mid - 1;
            }
        }

        list.add(ans1);
        list.add(ans2);

        return list;
    }
}
