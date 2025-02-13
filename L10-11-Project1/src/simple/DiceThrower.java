package simple;

public class DiceThrower {
	// 2 dice with face count of 6 each
	private Die die1, die2;
	private int rollCount;
	private int total;
	private int sixCount;
	private int countSame;
	private int maxSum;

	// TODO: Add fields.
	// Fields:
	// 1. The roll count.
	// 2. The total of all face values rolled.
	// 3. The count of face value 6.
	// 4. The count of same face value on both dice.
	// 5. The maximum sum of the face values in one roll.
	// Remember to update fields, when the dice are rolled.

	/**
	 * Creates a DiceThrower object.
	 */
	// TODO: Make a constructor that initialises all fields.
	public DiceThrower(){
		this.die1 = new Die();
		this.die2 = new Die();
		rollCount = rollCount;
		total = total;
		sixCount = sixCount;
		countSame = countSame;
		maxSum = 0;

	}

	// TODO: Add get methods for the fields.
	public Die getdie1(){
		return die1;
	}

	public Die getdie2(){
		return die2;
	}

	public int getRollCount(){
		return rollCount;

	}

	public int getTotal(){
		return total;

	}

	public int getSixCount(){
		return sixCount;

	}

	public int getCountSame(){
		return countSame;

	}

	public int getMaxSum(){
		return maxSum;

	}

	/**
	 * Rolls the 2 dice.
	 */
	public void roll() {
		// TODO: Roll the 2 dice.
		die1.roll();
		die2.roll();
		rollCount++;
		total = sum()+total;
		if(die1.getFaceValue()==6 || die2.getFaceValue()==6){
			sixCount++;
		}
		if(maxSum<sum()){
			maxSum = sum() ;
		}
		if(die1.getFaceValue()==die2.getFaceValue()){
			countSame ++;
		}
	}

	/**
	 * Returns the sum of the face values in a roll.
	 */
	public int sum() {
		// TODO
		int sum = die1.getFaceValue()+die2.getFaceValue();
		return sum;
	}

	/**
	 * Returns a textual description of the roll of the 2 dice.
	 * Example: Returns "(4,5)" for a roll of 4 and 5.
	 */
	public String rollDescription() {
		// TODO: Use the method: String.format().
		return String.format("(%d,%d)",die1.getFaceValue(),die2.getFaceValue());


	}
}
