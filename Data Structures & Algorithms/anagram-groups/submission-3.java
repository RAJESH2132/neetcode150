class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {
            char[] chr = str.toCharArray();
            Arrays.sort(chr);
            String sChr = new String(chr);

            if (!map.containsKey(sChr)) {
                map.put(sChr, new ArrayList<>());
                map.get(sChr).add(str);
            } else {
                map.get(sChr).add(str);
            }
        }
        return new ArrayList<>(map.values());
    }
}
