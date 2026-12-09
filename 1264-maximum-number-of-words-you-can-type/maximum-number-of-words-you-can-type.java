class Solution {
    public int canBeTypedWords(String text, String brokenLetters) {
        boolean[] broken = new boolean[26];
        for (int i = 0; i < brokenLetters.length(); i++) {
            broken[brokenLetters.charAt(i) - 'a'] = true;
        }
        String[] words = text.split(" ");
        int count = 0;
        for (int i = 0; i < words.length; i++) {
            boolean canType = true;
            for (int j = 0; j < words[i].length(); j++) {
                if (broken[words[i].charAt(j) - 'a']) {
                    canType = false;
                    break;
                }
            }
            if (canType) {
                count++;
            }
        }
        return count;
    }
}