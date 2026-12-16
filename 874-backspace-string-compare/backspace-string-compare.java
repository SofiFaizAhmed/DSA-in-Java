
class Solution {
    public boolean backspaceCompare(String s, String t) {

        StringBuilder a = new StringBuilder();
        StringBuilder b = new StringBuilder();

        for (char ch : s.toCharArray()) {
            if (ch != '#') {
                a.append(ch);
            } 
            else if (a.length() > 0) {
                a.deleteCharAt(a.length() - 1);
            }
        }

        for (char ch : t.toCharArray()) {
            if (ch != '#') {
                b.append(ch);
            } 
            else if (b.length() > 0) {
                b.deleteCharAt(b.length() - 1);
            }
        }

        return a.toString().equals(b.toString());
    }
}
