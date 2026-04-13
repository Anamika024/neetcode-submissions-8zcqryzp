class Solution {
    int len[];

    public String encode(List<String> strs) {
        int n = strs.size();
        len=new int[n];
        String res="";
        for(int i=0; i<n; i++) {
            len[i]=strs.get(i).length();
            res+=strs.get(i);
        }
        return res;
    }
    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();
        int start=0;
        for(int i=0; i<len.length; i++) {
            int l = len[i];
            list.add(str.substring(start, start+l));
            start+=l;
        }
        return list;

    }
}
