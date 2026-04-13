class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) {
            return false;
        }
        HashMap<Character, Integer> map1 = new HashMap<>();
        for(char c : s.toCharArray()){
            map1.put(c, map1.getOrDefault(c, 0)+1);
        }
        HashMap<Character, Integer> map2 = new HashMap<>();
        for(char c : t.toCharArray()){
            map2.put(c, map2.getOrDefault(c, 0)+1);
        }

        for(char c : s.toCharArray()) {
            if(map1.containsKey(c) && map2.containsKey(c)) {
                if(map1.get(c)!=map2.get(c)) {
                    return false;
                }
            }else {
                return false;
            }
        }

        return true;


    }
}
