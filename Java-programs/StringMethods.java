
    import java.util.*;

public class StringMethodsDemo {
    public static void main(String[] args) {

        String s = " Hello World ";

        // 1. length() → returns number of characters
        System.out.println(s.length());

        // 2. charAt(index) → returns character at given index
        System.out.println(s.charAt(1));

        // 3. substring(start, end) → extracts part of string
        System.out.println(s.substring(1, 5));

        // 4. equals() → compares two strings (case-sensitive)
        System.out.println(s.equals("Hello World"));

        // 5. equalsIgnoreCase() → compares ignoring case
        System.out.println(s.equalsIgnoreCase(" hello world "));

        // 6. compareTo() → compares lexicographically
        System.out.println("Apple".compareTo("Banana"));

        // 7. toLowerCase() → converts to lowercase
        System.out.println(s.toLowerCase());

        // 8. toUpperCase() → converts to uppercase
        System.out.println(s.toUpperCase());

        // 9. trim() → removes leading & trailing spaces
        System.out.println(s.trim());

        // 10. contains() → checks if substring exists
        System.out.println(s.contains("World"));

        // 11. indexOf() → returns first occurrence index
        System.out.println(s.indexOf('o'));

        // 12. lastIndexOf() → returns last occurrence index
        System.out.println(s.lastIndexOf('o'));

        // 13. replace(old, new) → replaces characters
        System.out.println(s.replace('o', 'x'));

        // 14. replaceAll(regex, new) → replaces using regex
        System.out.println(s.replaceAll("[aeiou]", "*"));

        // 15. split() → splits string into array
        String[] arr = s.split(" ");
        System.out.println(Arrays.toString(arr));

        // 16. concat() → joins two strings
        System.out.println(s.concat(" Java"));

        // 17. isEmpty() → checks if string is empty
        System.out.println(s.isEmpty());

        // 18. startsWith() → checks prefix
        System.out.println(s.startsWith(" He"));

        // 19. endsWith() → checks suffix
        System.out.println(s.endsWith("ld "));

        // 20. toCharArray() → converts string to char array
        char[] chars = s.toCharArray();
        System.out.println(Arrays.toString(chars));

        // 21. valueOf() → converts other types to string
        System.out.println(String.valueOf(123));

        // 22. intern() → returns canonical representation from string pool
        String s2 = new String("Hello").intern();
        System.out.println(s2);

        // BONUS: StringBuilder (mutable string)
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World"); // append → adds text efficiently
        System.out.println(sb);

    }
}
