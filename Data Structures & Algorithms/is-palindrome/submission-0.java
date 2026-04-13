class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder();
        //Filter out non-alphanumeric characters from the string(like " ", ?)
        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                sb.append(Character.toLowerCase(c));
            }
        }
        String str = sb.toString();
        // System.out.print(str);
        int i=0, j=str.length()-1;
        while(i<j) {
            if(str.charAt(i)!=str.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
