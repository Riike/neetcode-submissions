class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        HashMap<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            char[] chr = new char[26];
            for (char c : s.toCharArray()) chr[c - 'a'] += 1;

            String key = String.valueOf(chr);

            // if (!map.containsKey(key)) {
            //     map.put(key, new ArrayList<>());
            // }
            // map.get(key).add(s);

            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);

        }

        for (List<String> anagrams : map.values()) {
          result.add(anagrams);
        }

        return result;
    }
}
