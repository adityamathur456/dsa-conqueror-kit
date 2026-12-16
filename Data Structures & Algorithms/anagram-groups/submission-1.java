class Solution {
    private String hashCode(String str) {
        int[] freqArray = new int[26];

        for (char ch : str.toCharArray()) {
            freqArray[ch - 'a']++;
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < freqArray.length; i++) {
            sb.append('$' + freqArray[i]);
        }

        return sb.toString();
    }

    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> groupMap = new HashMap<>();

        for (String str : strs) {
            String hashKey = hashCode(str);
            groupMap.computeIfAbsent(hashKey, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(groupMap.values());
    }
}
