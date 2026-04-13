
class Pattern {

    public static void pattern1() {
        
        int n = 4;
        int m = 5;

        for(int i = 0 ; i<n ; i++ ) {
            for(int j=0 ; j<m ; j++) {
               if(i==0 || i==n-1 || j==0 || j==m-1) {
                System.out.print("*") ;
               }
               else {
                System.out.print(" ") ;
               }
            }
            System.out.println() ;
        }

    }

    public static void pattern2() {

        int n = 4 ;
        int m = 4 ;

        for(int i=0 ; i<n ; i++) {
            for(int j=0 ; j<m ; j++) {
                if(j<=i) {
                    System.out.print("*") ;
                }
                else {
                    System.out.print(" ") ;
                }
            } 
            System.out.println() ;
        }

    }

    public static void pattern3() {

        int n = 4;
        int m = 4;

        for(int i = n ; i>0 ; i--) {
            for(int j=1 ; j<=m ; j++) {
                if(j<=i) {
                    System.out.print("*") ;
                }
                else {
                    System.out.print(" ") ; 
                }
            }
            System.out.println() ;
        }

    }

    public static void pattern4() {

    }

    public static void main(String args[] ) {
            
        
        
    }

}