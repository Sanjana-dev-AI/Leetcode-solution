class Solution {

    // Trie Node
    static class TrieNode {
        TrieNode[] child = new TrieNode[26];

        // Is node par kitne previous words exactly end hue hain
        int count = 0;
    }

    public long countPrefixSuffixPairs(String[] words) {

        // Root of Trie
        TrieNode root = new TrieNode();

        long answer = 0;

        // Har word ko ek-ek karke process karenge
        for (String word : words) {

            int n = word.length();

            /*
             * ------------------------------------------------
             * BLOCK 1: Current word ko Trie mein traverse karo
             * ------------------------------------------------
             *
             * nodeAtLength[i]
             * = Trie node corresponding to word[0...i-1]
             *
             * Example:
             * word = "ababa"
             *
             * nodeAtLength[1] -> "a"
             * nodeAtLength[2] -> "ab"
             * nodeAtLength[3] -> "aba"
             * ...
             */
            TrieNode[] nodeAtLength = new TrieNode[n + 1];

            TrieNode node = root;
            nodeAtLength[0] = root;

            for (int i = 0; i < n; i++) {

                int index = word.charAt(i) - 'a';

                if (node.child[index] == null) {
                    node.child[index] = new TrieNode();
                }

                node = node.child[index];

                // Prefix of length i + 1 ka node save kar lo
                nodeAtLength[i + 1] = node;
            }

            /*
             * ------------------------------------------------
             * BLOCK 2: KMP Prefix Function calculate karo
             * ------------------------------------------------
             *
             * pi[i] = longest proper prefix of word[0...i]
             *        which is also a suffix.
             *
             * Example:
             * word = "ababa"
             *
             * pi = [0, 0, 1, 2, 3]
             */
            int[] pi = new int[n];

            for (int i = 1; i < n; i++) {

                int j = pi[i - 1];

                while (j > 0 && word.charAt(i) != word.charAt(j)) {
                    j = pi[j - 1];
                }

                if (word.charAt(i) == word.charAt(j)) {
                    j++;
                }

                pi[i] = j;
            }

            /*
             * ------------------------------------------------
             * BLOCK 3: Saare borders find karo
             * ------------------------------------------------
             *
             * Border = prefix + suffix dono same.
             *
             * Agar pi[n - 1] = L hai,
             * to length L ka prefix current word ka suffix bhi hai.
             *
             * Phir pi[L - 1] se next smaller border milega.
             */
            int borderLength = n;

            while (borderLength > 0) {

                /*
                 * nodeAtLength[borderLength]
                 * current word ke prefix of this length ko represent karta hai.
                 *
                 * Trie node ka count batayega:
                 * ye exact prefix pehle kitni baar word ke form mein aa chuka hai.
                 */
                answer += nodeAtLength[borderLength].count;

                // Next smaller border
                borderLength = pi[borderLength - 1];
            }

            /*
             * ------------------------------------------------
             * BLOCK 4: Current word ko Trie mein add karo
             * ------------------------------------------------
             *
             * Important:
             * Pehle count kar rahe hain,
             * phir current word ko add kar rahe hain.
             *
             * Isse sirf i < j wale pairs count honge.
             */
            nodeAtLength[n].count++;
        }

        return answer;
    }
}