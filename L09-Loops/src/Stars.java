public class Stars
{
    public void starExA(int rowCount)
    {
        for (int row = 1; row <= rowCount; row++) { //a
            System.out.print(row + ": ");
            int starCount = rowCount - row + 1;
            int dashCount = rowCount - starCount;
            for (int i = 1; i <= starCount; i++) {
                System.out.print("*");
            }
            for (int i = 1; i <= dashCount; i++) {
                System.out.print("-");
            }
            System.out.println();
        }

        System.out.println();

        for (int row = 1; row <= rowCount; row++) { //b
            System.out.printf("%2d: ", row);
            int dashCount = rowCount - row + 1;
            int starCount = rowCount - dashCount;
            for (int i = 2; i <= dashCount; i++) {
                System.out.print("-");
            }
            for (int i = 0; i <= starCount; i++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println();

        for (int row = 1; row <= rowCount; row++) { //c
            System.out.print(row + ": ");
            int starCount = rowCount - row + 1;
            int dashCount = rowCount - starCount;
            for (int i = 1; i <= dashCount; i++) {
                System.out.print("-");
            }
            for (int i = 1; i <= starCount; i++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println();

        for (int row = 1; row <= rowCount; row++){ //d
            System.out.print(row + ": ");
            if(row <= rowCount/2){
                int dashCount = rowCount - row + 1;
                int starCount = rowCount - dashCount + row;
                for (int i = 1; i <= (dashCount-starCount)/2; i++){
                    System.out.print("-");
                }
                for (int i = 1; i <= starCount; i++){
                    System.out.print("*");
                }
                for (int i = 1; i <= (dashCount-starCount)/2; i++){
                    System.out.print("-");
                }
            }
            else{
                int starCount = rowCount - row + 1;
                int dashCount = rowCount - starCount;
                for (int i = 1; i <= dashCount/2; i++){
                    System.out.print("-");
                }
                for (int i = 1; i <= starCount; i++){
                    System.out.print("*");
                }
                for (int i = 1; i <= dashCount/2; i++) {
                    System.out.print("-");
                }
            }
            System.out.println();
        }

        System.out.println();

        for (int row = 1; row <= rowCount; row++) { //a ingen streger
            System.out.print(row + ": ");
            int starCount = rowCount - row + 1;
            int dashCount = rowCount - starCount;
            for (int i = 1; i <= starCount; i++) {
                System.out.print("*");
            }
            for (int i = 1; i <= dashCount; i++) {
                System.out.print(" ");
            }
            System.out.println();
        }

        System.out.println();

        for (int row = 1; row <= rowCount; row++) { //b ingen streger
            System.out.printf("%2d: ", row);
            int dashCount = rowCount - row + 1;
            int starCount = rowCount - dashCount;
            for (int i = 2; i <= dashCount; i++) {
                System.out.print(" ");
            }
            for (int i = 0; i <= starCount; i++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println();

        for (int row = 1; row <= rowCount; row++) { //c ingen streger
            System.out.print(row + ": ");
            int starCount = rowCount - row + 1;
            int dashCount = rowCount - starCount;
            for (int i = 1; i <= dashCount; i++) {
                System.out.print(" ");
            }
            for (int i = 1; i <= starCount; i++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println();

        //d ingen streger
    }

}
