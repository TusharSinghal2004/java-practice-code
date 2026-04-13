
import java.util.Scanner;

class StringsNotes {
    public static void main(String[] args) {

        // Declaration
        String firstName = "Tony";
        String secondName = "Stark";

        // Concatenation
        String fullName = firstName + " " + secondName;
        System.out.println(fullName);

        // Length
        System.out.println(fullName.length());

        // Access characters
        for(int i = 0; i < fullName.length(); i++) {
            System.out.print(fullName.charAt(i) + " ");
        }
        System.out.println();

        // Compare strings
        String name1 = "Tony";
        String name2 = "Tony";
        System.out.println(name1.equals(name2));  // true

        // Substring
        System.out.println(fullName.substring(0, 4));

        // String → int
        String str = "123";
        int num = Integer.parseInt(str);
        System.out.println(num);

        // int → String
        int number = 456;
        String newStr = Integer.toString(number);
        System.out.println(newStr.length());

        // Input
        Scanner sc = new Scanner(System.in);
        String inputName = sc.next();
        System.out.println(inputName);

        sc.close();
    }
}