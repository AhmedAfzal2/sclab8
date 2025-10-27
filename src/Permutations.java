import java.util.*;

public class Permutations {
    private static void permute(char[] chars, int index, List<String> result) {
        if (index == chars.length - 1) {
            result.add(new String(chars));
            return;
        }

        // swap current character with every other character
        // on next recursive call, swap the next char in this permutation with every other char
        for (int i = index; i < chars.length; i++) {
            swap(chars, index, i);
            permute(chars, index + 1, result);
            swap(chars, index, i);
        }
    }

    private static void swap(char[] chars, int index1, int index2) {
        char temp = chars[index1];
        chars[index1] = chars[index2];
        chars[index2] = temp;
    }

    public static List<String> permutations(String str, boolean duplicates) {
        List<String> result = new ArrayList<String>();

        if (str == null || str.isEmpty()) {
            System.out.println("Invalid input string.");
            return result;
        }

        char[] chars = str.toCharArray();
        permute(chars, 0, result);

        if (!duplicates) {
            // put result in set to remove duplicates
            Set<String> noDuplicates = new LinkedHashSet<>(result);
            result = new ArrayList<>(noDuplicates);
        }

        return result;
    }
}
