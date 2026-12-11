// class Solution {
    // public void solve(int open, int close, String s, List<String> list) {
    //     if(open == 0 && close == 0) {
    //         list.add(s);
    //         return;
    //     }
    //     if(open == close) {
    //         solve(open-1, close, s + "(", list);
    //     } else {
    //         solve(open-1, close, s + "(", list);
    //         solve(open, close-1, s + ")", list);
    //     }
    // }
    // ===========

    // public void solve(int open, int close, String s, List<String> list) {

    //     if (open == 0 && close == 0) {
    //         list.add(s);
    //         return;
    //     }

    //     if (open > 0) {
    //         solve(open - 1, close, s + "(", list);
    //     }

    //     if (close > open) {
    //         solve(open, close - 1, s + ")", list);
    //     }
    // }

    //     public List<String> generateParenthesis(int n) {
    //         int open = n;
    //         int close = n;
    //         List<String> list = new ArrayList<>();
    //         solve(open,close,"", list);
    //         return list;
    //     }
    // }

class Solution {
    public void solve(int open, int close, String s, List<String> list) {
        if (open == 0 && close == 0) {
            list.add(s);
            return;
        }

        if (open == close) {
            solve(open - 1, close, s + "(", list);
        } else {
            if (open > 0) {
                solve(open - 1, close, s + "(", list);
            }

            if (close > 0) {
                solve(open, close - 1, s + ")", list);
            }
        }
    }

    public List<String> generateParenthesis(int n) {
        List<String> list = new ArrayList<>();
        solve(n, n, "", list);
        return list;
    }
}