/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/quick-sort/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {

    public void quickSort(int[] arr, int low, int high) {

        if (low >= high) {
            return;
        }

        int m = partition(arr, low, high);

        quickSort(arr, low, m - 1);
        quickSort(arr, m + 1, high);
    }

    private int partition(int[] arr, int low, int high) {

        int pivot = arr[low];
        int i = low;

        for (int j = low + 1; j <= high; j++) {

            if (arr[j] <= pivot) {
                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[low];
        arr[low] = arr[i];
        arr[i] = temp;

        return i;
    }
}

