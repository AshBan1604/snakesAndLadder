package snakesAndLadder;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Main {

	public static void main(String[] args) {
		
		Dice dice = new Dice(2);
		
		Snakes snake1 = new Snakes(15, 6);
		Snakes snake2 = new Snakes(30, 11);
		Snakes snake3 = new Snakes(59, 22);
		Snakes snake4 = new Snakes(99, 2);
		
		List<Snakes> listOfSnakes = new ArrayList<>();
		listOfSnakes.add(snake1);
		listOfSnakes.add(snake2);
		listOfSnakes.add(snake3);
		listOfSnakes.add(snake4);
		
		List<Ladder> listOfLadders = new ArrayList<>();
		Ladder ladder1 = new Ladder(10, 16);
		Ladder ladder2 = new Ladder(24, 34);
		Ladder ladder3 = new Ladder(45, 78);
		Ladder ladder4 = new Ladder(54, 90);
		
		listOfLadders.add(ladder1);
		listOfLadders.add(ladder2);
		listOfLadders.add(ladder3);
		listOfLadders.add(ladder4);
		
		Players player1 = new Players("Ashish",0);
		Players player2 = new Players("Manoj",0);
		Players player3 = new Players("Neel",0);
		Players player4 = new Players("Ryan",0);
		
		Queue<Players> listOfPlayers = new LinkedList<Players>();
		listOfPlayers.add(player1);
		listOfPlayers.add(player2);
		listOfPlayers.add(player3);
		listOfPlayers.add(player4);
		
		GamePlay gamePlay = new GamePlay(100, dice, listOfLadders, listOfSnakes, listOfPlayers);
		gamePlay.startGame();
	}

}
