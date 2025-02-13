package simple;

import java.util.Random;

public class Die {
	// number of faces
	private int faceCount;
	// value of upper face
	private int faceValue;
	private Random random = new Random();

	/**
	 * Creates a die with the given face count and a random face value.
	 */
	public Die(int faceCount) {
		this.faceCount = faceCount;
		this.faceValue = random.nextInt(1,faceCount+1);

	}

	/**
	 * Creates a die with 6 faces and a random face value.
	 */
	public Die() {
		this.faceCount = 6;
		this.faceValue = random.nextInt(1,7);
	}

	/**
	 * Get faeCount and faceValue
	 */
	public int getFaceCount(){
		return faceCount;
	}

	public int getFaceValue(){
		return faceValue;
	}

	/**
	 * Rolls the die, resulting in a new face value.
	 */
	public void roll() {
		this.faceValue = random.nextInt(1,faceCount+1);
	}
}