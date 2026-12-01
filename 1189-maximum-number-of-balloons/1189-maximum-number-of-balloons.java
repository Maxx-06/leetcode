class Solution {
    public int maxNumberOfBalloons(String text) {
        int[] arr = new int[26];

        for (int i = 0; i < text.length(); i++) {
            arr[text.charAt(i) - 'a']++;
        }

        String str = "balloon";
        int count = 0;
        boolean flag = true;

        while (flag) {
            for (int i = 0; i < 7; i++) {
                char ch = str.charAt(i);
                if (arr[ch - 'a'] <= 0) {
                    flag = false;
                    break;
                } else {
                    arr[ch - 'a']--;
                }
            }

            if (flag)
                count++;
        }

        return count;

    }
}