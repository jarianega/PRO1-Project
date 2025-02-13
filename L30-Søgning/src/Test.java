import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        int[] numbers1 = {7, 56, 34, 3, 7, 14, 13, 4};
        int[] numbers2 = {7, 9, 13, 7, 9, 13};
        int[] numbers3 = {7, 9, 13, 13, 9, 7};
        int[] numbers4 = {7, 9, 9, 9, 13, 9, 13};
        int[] numbers5 = {7, 9, 9, 9, 9, 13, 13};

        ArrayList<Player> players = new ArrayList<>(List.of(
                new Player("navn1", 150, 50, 60),
                new Player("navn2", 160, 60, 50),
                new Player("navn3", 170, 70, 40),
                new Player("navn4", 180, 80, 30),
                new Player("navn5", 190, 90, 20),
                new Player("navn6", 200, 100, 10)
        ));

        ArrayList<String> list = new ArrayList<>(List.of(
                "a given String",
                "another String",
                "a given String",
                "another String",
                "not an int"
        ));

        int[] t1 = {4, 3, 12, 5, 7, -4, 1, 8, 12};

        int[] numbers6 = {6, 4, 8, 13, 7};
        ArrayList<Integer> numbers7 = new ArrayList<>(List.of(6, 4, 8, 13, 7));

        System.out.println("Uneven number exists in numbers? " + linearSearchUnevenNumberExists(numbers1));

        System.out.println("First number belonging to the interval [10;15] is " + linearSearchFirstNumberInterval(numbers1));

        System.out.println("Two adjacent numbers are the same in numbers2? " + linearSearchAdjacentSame(numbers2));
        System.out.println("Two adjacent numbers are the same in numbers3? " + linearSearchAdjacentSame(numbers3));
        System.out.println("Four adjacent numbers are the same in numbers4? " + linearSearchNAdjacentSame(numbers4, 4));
        System.out.println("Four adjacent numbers are the same in numbers5? " + linearSearchNAdjacentSame(numbers5, 4));

        System.out.println("Player with 30 scored goals is (found linear): " + findPlayerLinear(players, 3));
        System.out.println("Player with 30 scored goals is (found binary): " + findPlayerBinary(players, 3));

        System.out.println("Player with a height less than 170 cm and with more than 50 scored goals is (found linear): " + findPlayerName(players));

        System.out.println("All indexes of 'a given String' in 'list': " + findAllIndices(list, "a given String"));

        System.out.println(repeatedChars("vnhstxxxaby", 3));
        System.out.println(repeatedChars("vnhstxxxaby", 4));

        System.out.println(searchSum(t1, 9));

        System.out.println(linearSearchListArray(numbers6, 13));
        System.out.println(linearSearchListArrayList(numbers7, 13));

        System.out.println(squareRootLinear(3));
        System.out.println(squareRootBinary(3));
    }

    public static boolean linearSearchUnevenNumberExists(int[] numbers) { // opg1 - kriteriet for en søgning er, at man stopper, når man har fundet det, man leder efter
        boolean found = false;
        int i = 0;
        while (!found && i < numbers.length) {
            int k = numbers[i];
            if (k % 2 == 1) {
                found = true;
            } else {
                i++;
            }
        }
        return found;
    }

    public static int linearSearchFirstNumberInterval(int[] numbers) { // opg2
        int value = -1;
        int i = 0;
        while (value == -1 && i < numbers.length) {
            int k = numbers[i];
            if (10 <= k && k <= 15) {
                value = k;
            } else {
                i++;
            }
        }
        return value;
    }

    public static boolean linearSearchAdjacentSame(int[] numbers) { // opg3
        boolean same = false;
        int i = 0;
        while (!same && i < numbers.length-1) {
            int k = numbers[i];
            if (k == numbers[i + 1]) {
                same = true;
            } else {
                i++;
            }
        }
        return same;
    }

    public static boolean linearSearchNAdjacentSame(int[] numbers, int n) { // opg3
        boolean same = false;
        int i = 0;
        while (!same && i < numbers.length + 1 - n) {
            if (match0(numbers, i, n)) {
                same = true;
            } else {
                i++;
            }
        }
        return !same;
    }

    private static boolean match0(int[] numbers, int i, int n) { // opg3
        boolean foundDiff = false;
        int value = numbers[i];
        int j = i + 1;
        while (!foundDiff && j < i + n){
            if(numbers[j] != value){
                foundDiff = true;
            }
            else{
                j++;
            }
        }
        return !foundDiff;
    }

    public static Player findPlayerLinear(ArrayList<Player> players, int score) { // opg4 a)
        Player player = null;
        int i = 0;
        while (player == null && i < players.size()) {
            Player k = players.get(i);
            if (k.getScoredGoals() == score) {
                player = k;
            } else {
                i++;
            }
        }
        return player;
    }

    public static Player findPlayerBinary(ArrayList<Player> players, int score) { // opg4 b)
        Player player = null;
        int left = 0;
        int right = players.size() - 1;
        while (player == null && left <= right) {
            int middle = (left + right) / 2;
            Player k = players.get(middle);
            if (k.getScoredGoals() == score) {
                player = k;
            } else if (k.getScoredGoals() > score) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }
        return player;
    }

    public static String findPlayerName(ArrayList<Player> players) { // opg4 c)
        String player = "";
        int i = 0;
        while (player.equals("") && i < players.size()) {
            Player k = players.get(i);
            if (k.getHeight() < 170 && k.getScoredGoals() > 50) {
                player = k.getName();
            } else {
                i++;
            }
        }
        return player;
    }

    public static ArrayList<Integer> findAllIndices(ArrayList<String> list, String target) { // opg5
        ArrayList<Integer> indeksList = new ArrayList<>();
        int i = 0;
        while (i < list.size()) {
            String k = list.get(i);
            if (k.equals(target)) {
                indeksList.add(i);
            }
            i++;
        }
        return indeksList;
    }

    /**
     * Pre: k is positive
     */
    public static boolean repeatedChars(String s, int k) { // opg6
        boolean repeatedKChars = false;
        int i = 0;
        while (!repeatedKChars && i < s.length()) {
            char c = s.charAt(i);
            if (match1(s, c, k, i)) {
                repeatedKChars = true;
            } else {
                i++;
            }
        }
        return repeatedKChars;
    }

    private static boolean match1(String s, char c, int k, int i) { // opg6
        boolean foundDiff = false;
        int j = 0;
        while (!foundDiff && i + j < s.length()) {
            char c1 = s.charAt(i + j);
            if (c1 != c) {
                foundDiff = true;
            } else {
                j++;
            }
        }
        return j == k;
    }

    /**
     * Pre: total is positive
     */
    public static int searchSum(int[] t, int total) { // opg7
        int indeks = -1;
        int i = 0;
        while (indeks == -1 && i < t.length) {
            if (match2(t, total, i)) {
                indeks = i;
            } else {
                i++;
            }
        }
        return indeks;
    }

    private static boolean match2(int[] t, int total, int i) { // opg7
        boolean found = false;
        int j = 1;
        while (!found && i + j < t.length) {
            if (calculateSumBetweenPositions(t, i, j) == total) {
                found = true;
            } else {
                j++;
            }
        }
        return found;
    }

    private static int calculateSumBetweenPositions(int[] t, int i, int j) { // opg7
        int sum = 0;
        for (int x = i; x <= i + j; x++) {
            sum += t[x];
        }
        return sum;
    }

    public static int linearSearchListArray(int[] numbers, int target) { // opg8
        int indeks = -1;
        int i = 0;
        while (indeks == -1 && i < numbers.length) {
            int k = numbers[i];
            if (k == target) {
                if (i == 0) {
                    return 0;
                } else {
                    int k0 = numbers[i - 1];
                    numbers[i - 1] = k;
                    numbers[i] = k0;
                    indeks = i - 1;
                }
            } else {
                i++;
            }
        }
        return indeks;
    }

    public static int linearSearchListArrayList(ArrayList<Integer> numbers, int target) { //opg8
        int indeks = -1;
        int i = 0;
        while (indeks == -1 && i < numbers.size()) {
            int k = numbers.get(i);
            if (k == target) {
                if (i == 0) {
                    return 0;
                } else {
                    Collections.swap(numbers, i, i - 1);
                    indeks = i - 1;
                }
            } else {
                i++;
            }
        }
        return indeks;
    }

    public static int squareRootLinear(int n) { // opg9 ikke rigtig
        int r = 0;
        int k = 0;
        int i = 0;
        while (n < (r + 1) * (r + 1)) {
            if (r * r <= n) {
                k = r;
            } else {
                r++;
            }
        }
        return k;
    }

    public static int squareRootBinary(int n) { // opg9 ikke rigtig
        int left = 0;
        int right = n;
        int r = 0;
        int k = 0;
        while (n < (r + 1) * (r + 1)) {
            int middle = (left+right) / 2;
            if (r * r == n) {
                k = r;
            }
            else if (r * r < n) {
                left = middle + 1;
            }
            else {
                right = middle - 1;
            }
        }
        return k;
    }
}