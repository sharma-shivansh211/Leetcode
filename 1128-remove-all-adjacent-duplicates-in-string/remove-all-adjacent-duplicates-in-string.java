class Solution {
    public String removeDuplicates(String s) {
        StringBuilder soln = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (soln.length() > 0 && soln.charAt(soln.length() - 1) == ch) soln.deleteCharAt(soln.length() - 1);
            else soln.append(ch);
        }
        return soln.toString();
    }
}