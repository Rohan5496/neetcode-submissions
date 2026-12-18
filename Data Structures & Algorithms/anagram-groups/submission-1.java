class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap();

        for(int i = 0 ; i <strs.length; i++) {
            String str = strs[i];
            char[] charArray = str.toCharArray(); 
            Arrays.sort(charArray);
            String key = new String(charArray);

            List<String> list = map.getOrDefault(key, new ArrayList());
            list.add(str);
            map.put(key, list);
        }
        return new ArrayList(map.values());
    }

}