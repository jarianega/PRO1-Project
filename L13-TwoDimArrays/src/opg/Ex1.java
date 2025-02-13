package opg;

public class Ex1 {
    public static void main(String[] args) {
        int[][] array = {
                {0, 4, 3, 9, 6},
                {1, 3, 5, 2, 2},
                {3, 3, 1, 0, 1},
                {0, 0, 9, 7, 1}
        };
        print(array);
        setValueAt(array, 2, 1, 5);
        System.out.println(getValueAt(array, 2, 1));
        System.out.println(sumRow(array, 0));
        System.out.println(sumColumn(array, 0));
        System.out.println(sum(array));
    }


    public static void print(int[][] numbers){
        for(int row = 0; row < numbers.length; row++){
            for(int col = 0; col < numbers[row].length; col++){
                System.out.print(numbers[row][col]);
            }
            System.out.println();
        }
    }

    public static int getValueAt(int[][] numbers, int row, int col){
        int value = numbers[row][col];
        return value;
    }

    public static void setValueAt(int[][] numbers, int row, int col, int value){
        numbers[row][col] = value;
    }

    public static int sumRow(int[][] numbers, int row){
        int sumRow = 0;
        for(int col = 0; col < numbers[row].length; col++){
            sumRow += numbers[row][col];
        }
        return sumRow;
    }

    public static int sumColumn(int[][] numbers, int col){
        int sumCol = 0;
        for(int row = 0; row < numbers.length; row++){
            sumCol += numbers[row][col];
        }
        return sumCol;
    }

    public static int sum(int[][] numbers){
        int sum = 0;
        for(int row = 0; row < numbers.length; row++){
            for(int col = 0; col < numbers[row].length; col++){
                sum += numbers[row][col];
            }
        }
        return sum;
    }
}
