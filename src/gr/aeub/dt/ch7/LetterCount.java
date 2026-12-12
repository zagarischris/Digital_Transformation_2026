package gr.aeub.dt.ch7;

public class LetterCount {

    /**
     * Counts how many times a letter appears in a string.
     * @param s the string to search in.
     * @param letter the letter to count.
     * @return the number of times letter appears in s.
     */
    public static int countLetters(String s, char letter) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == letter) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countLetters("banana", 'a')); // 3
    }
}
