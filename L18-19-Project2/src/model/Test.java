package model;

public class Test {
    public static void main(String[] args) {
        YatzyDice die = new YatzyDice();
        int[] values = {1, 1, 1, 2, 2};
        die.setValues(values);
        //System.out.println(Arrays.toString(die.frequency()));

        System.out.println(die.sameValuePoints(3));
        System.out.println(die.onePairPoints());
        System.out.println("two pair " + die.twoPairPoints());
        System.out.println(die.threeSamePoints());
        System.out.println(die.fullHousePoints());
        System.out.println(die.smallStraightPoints());
        System.out.println(die.yatzyPoints());
    }
}
