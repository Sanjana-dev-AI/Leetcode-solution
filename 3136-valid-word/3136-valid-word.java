class Solution {
    public boolean isValid(String word) {
        if (word.length() < 3) {
            return false;
        }

        boolean vowel = false;
        boolean consonant = false;

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);

            // Check if character is letter or digit
            if (!Character.isLetterOrDigit(ch)) {
                return false;
            }

            // Check vowel
            if (ch == 'a' || ch == 'e' || ch == 'i' || 
                ch == 'o' || ch == 'u' ||
                ch == 'A' || ch == 'E' || ch == 'I' || 
                ch == 'O' || ch == 'U') {
                vowel = true;
            }

            // Check consonant
            else if (Character.isLetter(ch)) {
                consonant = true;
            }
        }

        return vowel && consonant;
    }
}