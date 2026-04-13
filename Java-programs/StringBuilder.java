import java.util.*;

public class StringBuilder {
    public static void main(String args[]) {

        // 1. Declaration
        StringBuilder sb = new StringBuilder("Tony");
        System.out.println("Original: " + sb);

        // 2. Get Character
        System.out.println("Char at index 0: " + sb.charAt(0));

        // 3. Set Character
        sb.setCharAt(0, 'P');
        System.out.println("After setCharAt: " + sb);

        // 4. Insert Character
        sb.insert(0, 'S');
        System.out.println("After insert: " + sb);

        // 5. Delete Character
        sb.delete(0, 1);
        System.out.println("After delete: " + sb);

        // 6. Append
        sb.append(" Stark");
        System.out.println("After append: " + sb);

        // 7. Length
        System.out.println("Length: " + sb.length());

        // 8. Reverse
        for(int i = 0; i < sb.length()/2; i++) {
            int front = i;
            int back = sb.length() - i - 1;

            char frontChar = sb.charAt(front);
            char backChar = sb.charAt(back);

            sb.setCharAt(front, backChar);
            sb.setCharAt(back, frontChar);
        }

        System.out.println("Reversed: " + sb);
    }
}