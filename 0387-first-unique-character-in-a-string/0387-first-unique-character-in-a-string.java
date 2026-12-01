
// class Solution {
//     public int firstUniqChar(String s) {
//         HashMap<Character, Integer> map = new HashMap<>();

//         for(int i = 0; i < s.length(); i++) {
//             char ch = s.charAt(i);

//             if(map.containsKey(ch)) {
//                 map.put(ch, map.get(ch) + 1);
//             }
//             else {
//                 map.put(ch, 1);
//             }
//         }

//         for(int i = 0; i < s.length(); i++) {
//             char ch = s.charAt(i);

//             if(map.get(ch) == 1) {
//                 return i;
//             }
//         }

//         return -1;
//     }
// }


class Solution {
    public int firstUniqChar(String s) {
           int[] count = new int[26];

        for(char c : s.toCharArray()){
            count[c - 'a']++;
        }

        for(int i = 0 ; i < s.length() ; i ++){
            char letter = s.charAt(i);
            if(count[letter - 'a'] == 1){
                return i;
            }
        }
        return -1;
    }
}