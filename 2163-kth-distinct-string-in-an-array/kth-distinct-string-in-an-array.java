class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> hm = new LinkedHashMap<>();
        for (int i = 0; i < arr.length; i++) {
            hm.put(arr[i], hm.getOrDefault(arr[i], 0) + 1);
        }

        List<String> list = new ArrayList<>();
        for (String st : hm.keySet()) {
            if (hm.get(st) == 1) {
                list.add(st);
            }
        }

        if (k <= list.size()) {
            return list.get(k - 1);
        }
        return "";
    }
}
