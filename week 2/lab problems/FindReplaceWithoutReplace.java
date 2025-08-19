import java.util.ArrayList;
import java.util.Scanner;

public class FindReplaceWithoutReplace {

    public static ArrayList<Integer> findOccurrences(String text, String sub) {
        ArrayList<Integer> positions = new ArrayList<>();
        int index = 0;
        while ((index = text.indexOf(sub, index)) != -1) {
            positions.add(index);
            index += 1;
        }
        return positions;
    }

    public static String manualReplace(String text, String sub, String replacement) {
        ArrayList<Integer> positions = findOccurrences(text, sub);
        if (positions.size() == 0) {
            return text;
        }
        StringBuilder result = new StringBuilder();
        int subLen = sub.length();
        int prevIndex = 0;

        for (int pos : positions) {
            for (int i = prevIndex; i < pos; i++) {
                result.append(text.charAt(i));
            }
            result.append(replacement);
            prevIndex = pos + subLen;
        }
        for (int i = prevIndex; i < text.length(); i++) {
            result.append(text.charAt(i));
        }
        return result.toString();
    }

    public static boolean compareWithBuiltIn(String text, String sub, String replacement) {
        String manualResult = manualReplace(text, sub, replacement);
        String builtInResult = text.replace(sub, replacement);
        return manualResult.equals(builtInResult);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the text:");
        String text = sc.nextLine();
        System.out.println("Enter the substring to find:");
        String sub = sc.nextLine();
        System.out.println("Enter the replacement string:");
        String replacement = sc.nextLine();

        String manualResult = manualReplace(text, sub, replacement);
        String builtInResult = text.replace(sub, replacement);
        boolean comparison = compareWithBuiltIn(text, sub, replacement);

        System.out.println("Manual replace result:");
        System.out.println(manualResult);
        System.out.println("Built-in replace result:");
        System.out.println(builtInResult);
        System.out.println("Are both results equal? " + comparison);
    }
}
