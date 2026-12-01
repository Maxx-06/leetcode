
class Pair {
    char ch;
    int freq;

    Pair(char ch, int freq) {
        this.ch = ch;
        this.freq = freq;
    }
}

class Solution {
    public String removeDuplicates(String str, int k) {

        Stack<Pair> stack = new Stack<>();
        char[] arr = str.toCharArray();

        for (int i = 0; i < arr.length; i++) {

            char current = arr[i];

            if (stack.isEmpty() || stack.peek().ch != current) {
                stack.push(new Pair(current, 1));
            }
            else {
                stack.peek().freq++;

                if (stack.peek().freq == k) {
                    stack.pop();
                }
            }
        }

        StringBuilder result = new StringBuilder();

        for (Pair p : stack) {
            for (int j = 0; j < p.freq; j++) {
                result.append(p.ch);
            }
        }

        return result.toString();
    }
}
