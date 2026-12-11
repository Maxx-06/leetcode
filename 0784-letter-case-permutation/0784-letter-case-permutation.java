
class Solution {

    public void solve(String s, int i, List<String> list, String output) {

        if (i == s.length()) {
            list.add(output);
            return;
        }

        char ch = s.charAt(i);

        if (Character.isDigit(ch)) {
            solve(s, i + 1, list, output + ch);
        } 
        else {
            solve(s, i + 1, list, output + Character.toLowerCase(ch));

            solve(s, i + 1, list, output + Character.toUpperCase(ch));
        }
    }

    public List<String> letterCasePermutation(String s) {

        List<String> list = new ArrayList<>();

        solve(s, 0, list, "");

        return list;
    }
}
