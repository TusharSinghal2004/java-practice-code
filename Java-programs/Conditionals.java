
class Loops {

    public static void main(String args[]) {

        int marks = 75;

        //if else loop//

        if(marks >= 90) {
            System.out.println("Grade A");
        } else if(marks >= 75) {
            System.out.println("Grade B");
        } else if(marks >= 50) {
            System.out.println("Grade C");
        } else {
            System.out.println("Fail");
        }

        // switch statement//

        int day = 2;

        switch(day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            default:
                System.out.println("Invalid");
        }
    }

    //ternary operator
    // condition ? value_if_true : value_if_false;

    int age = 30 ;
    String result = (age>18 ) ? "Adult" : "Minor" ;


}