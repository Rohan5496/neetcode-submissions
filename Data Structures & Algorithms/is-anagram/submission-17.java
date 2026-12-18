class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) {
            return false;
        }
        Map<Character, Integer> source = init(s);
        Map<Character, Integer> target = init(t);
        for (Map.Entry<Character, Integer> e : target.entrySet()) {
            char key = e.getKey();
            int targetValue = e.getValue();

            if (source.containsKey(key)) {
                if(source.get(key) != targetValue) {
                    return false;
                }
            } else {
                return false;
            }

        }
        return true;
    }

    Map<Character, Integer> init(String s) {
        Map<Character, Integer> map = new HashMap();
        for (int i=0 ; i < s.length() ; i++) {
            char c = s.charAt(i);
            map.put(s.charAt(i), map.getOrDefault(c, 0 ) + 1);
        }
        return map;
    }
}
