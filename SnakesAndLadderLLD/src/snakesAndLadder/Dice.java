package snakesAndLadder;

import java.util.Random;

public class Dice {

	int numberOfDice;
	
	public Dice(int numOfDice) {
		numberOfDice = numOfDice;
	}
	
	public int diceRoll() {
		Random random = new Random();
        int num = random.nextInt(6*numberOfDice) + 1;
		return num;
	}

}
