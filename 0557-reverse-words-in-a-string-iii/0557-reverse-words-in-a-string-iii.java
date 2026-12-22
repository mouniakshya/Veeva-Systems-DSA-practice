class Solution {
    public String reverseWords(String s) {
        // 1. Split the sentence into an array of words
        String[] words = s.split(" ");
        
        // 2. Reverse each word inside the array without StringBuilder
        for (int i = 0; i < words.length; i++) {
            String rev = "";
            for (int j = words[i].length() - 1; j >= 0; j--) {
                rev = rev + words[i].charAt(j);
            }
            words[i] = rev;
        }
        
        // 3. Join all reversed words back with a space
        return String.join(" ", words);
    }
}
