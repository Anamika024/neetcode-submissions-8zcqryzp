class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans = new ArrayList<>();
        boolean[] seen = new boolean[strs.length];
        List<String> zero = new ArrayList<>();
        for(int i=0; i<strs.length; i++) {
            String s = strs[i];
            // System.out.print(s.length() + " ");
            List<String> list = new ArrayList<>();
            // HashSet<String> set = new HashSet<>();
            // if(!seen[i] && s.length()==0) {
            //     zero.add(s);
            //     seen[i]=true;
            // }
            if(!seen[i]) {
                list.add(s);
                seen[i]=true;
                for(int j=i+1; j<strs.length; j++) {
                    String t = strs[j];
                    if(isAnagram(s, t)) {
                        list.add(t);
                        seen[j]=true;
                    }
                }
                ans.add(list);
                // ans.add(new ArrayList<>(set));
            }
        }
        // if(zero.size()>0) {
        //     ans.add(zero);
        // }
        return ans;

    }
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) {
            return false;
        }
        HashMap<Character, Integer> map = new HashMap<>();
        for(char c : s.toCharArray()){
            map.put(c, map.getOrDefault(c, 0)+1);
        }
        for(char c : t.toCharArray()){
            if(!map.containsKey(c)) {
                return false;
            }
            map.put(c, map.getOrDefault(c, 0)-1);
            if(map.get(c)==0) {
                map.remove(c);
            }
        }
        return map.isEmpty();
    }
}
