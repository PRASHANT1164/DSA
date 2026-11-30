
class Solution {
    public String reverseWords(String s) {
        // BRUTE FORCE METHOD

        // StringBuilder sb = new StringBuilder(s);
        // StringBuilder ans = new StringBuilder();

        // // Step 1: Reverse the entire string
        // int start = 0;
        // int end = sb.length() - 1;

        // while (start < end) {
        //     char ch = sb.charAt(start);
        //     sb.setCharAt(start, sb.charAt(end));
        //     sb.setCharAt(end, ch);

        //     start++;
        //     end--;
        // }

        // // Step 2: Extract and reverse individual words
        // int i = 0;

        // while (i < sb.length()) {

        //     // Skip extra spaces
        //     while (i < sb.length() && sb.charAt(i) == ' ') {
        //         i++;
        //     }

        //     StringBuilder word = new StringBuilder();

        //     // Extract one word
        //     while (i < sb.length() && sb.charAt(i) != ' ') {
        //         word.append(sb.charAt(i));
        //         i++;
        //     }

        //     // Reverse the extracted word
        //     start = 0;
        //     end = word.length() - 1;

        //     while (start < end) {
        //         char ch = word.charAt(start);
        //         word.setCharAt(start, word.charAt(end));
        //         word.setCharAt(end, ch);

        //         start++;
        //         end--;
        //     }

        //     // Append word to answer
        //     if (word.length() > 0) {
        //         if (ans.length() > 0) {
        //             ans.append(" ");
        //         }

        //         ans.append(word);
        //     }
        // }

        // return ans.toString();



        // OPTIMAL METHOD

         String[] arr = s.trim().split("\\s+");

        StringBuilder sb = new StringBuilder();

        for (int i = arr.length - 1; i >= 0; i--) {
            sb.append(arr[i]);

            if (i != 0) {
                sb.append(" ");
            }
        }

        return sb.toString();
    }
}
