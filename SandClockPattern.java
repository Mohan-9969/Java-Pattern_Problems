
public class SandClockPattern{
    public static void main(String[] args) {
        int num=5;
        // i=1 star=5 num=5 space=0
        // i=2 star=4 num=5 space=1
        // i=3 star=3 num=5 space=2
        // i=4 star=2 num=5 space=3
        // i=5 star=1 num=5 space=4

        for(int i=1;i<=num;i++){
            for(int j=1;j<=i-1;j++){
                System.out.print(" ");
            }
            for(int k=1;k<=num-i+1;k++){
                System.out.print("* ");
            }
            System.out.println();
        }
        // i=1 star=1 num=5 space=4
        // i=2 star=2 num=5 space=3
        // i=3 star=3 num=5 space=2
        // i=4 star=4 num=5 space=1
        // i=5 star=5 num=5 space=0

        for(int i=1;i<=num;i++){
            for(int j=1;j<=num-i;j++){
                System.out.print(" ");

            }
            for(int k=1;k<=i;k++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}

//Output
// * * * * * 
//  * * * * 
//   * * * 
//    * * 
//     * 
//     * 
//    * * 
//   * * * 
//  * * * * 
// * * * * * 