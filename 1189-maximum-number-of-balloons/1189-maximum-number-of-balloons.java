// class Solution {
//     public int maxNumberOfBalloons(String text) {
//         int[] arr = new int[26];

//         for (int i = 0; i < text.length(); i++) {
//             arr[text.charAt(i) - 'a']++;
//         }

//         String str = "balloon";
//         int count = 0;
//         boolean flag = true;

//         while (flag) {
//             for (int i = 0; i < 7; i++) {
//                 char ch = str.charAt(i);
//                 if (arr[ch - 'a'] <= 0) {
//                     flag = false;
//                     break;
//                 } else {
//                     arr[ch - 'a']--;
//                 }
//             }

//             if (flag)
//                 count++;
//         }

//         return count;

//     }
// }


class Solution {
    public int maxNumberOfBalloons(String text) {
        int[] arr = new int[26];

        for (int i = 0; i < text.length(); i++) {
            arr[text.charAt(i) - 'a']++;
        }

        // String str = "balloon";
        // b -> 1
        // a -> 1
        // l -> 2
        // o -> 2
        // n -> 1
        int min = Integer.MAX_VALUE;

        min = Math.min(min , arr['b' - 'a']); //b  
        min = Math.min(min , arr['a' - 'a']); //a  
        min = Math.min(min , arr['l' - 'a']/2); //l  
        min = Math.min(min , arr['o' - 'a']/2); //o  
        min = Math.min(min , arr['n' - 'a']); //n  
        return min;     
    }
}