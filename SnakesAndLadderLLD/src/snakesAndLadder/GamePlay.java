package snakesAndLadder;

import java.util.List;
import java.util.Queue;

public class GamePlay {

	int size;
	Dice dice;
	List<Ladder> listOfLadders;
	List<Snakes> listOfSnakes;
	Queue<Players> listOfPlayers;
	int position=1;
	
	public GamePlay(int size, Dice dice, List<Ladder> listOfLadders, List<Snakes> listOfSnakes, Queue<Players> listOfPlayers) {
		this.size=size;
		this.dice=dice;
		this.listOfLadders=listOfLadders;
		this.listOfSnakes=listOfSnakes;
		this.listOfPlayers=listOfPlayers;
	}
	
	public void startGame() {
		
		while(listOfPlayers.size()>1) {
			Players currentPlayer = listOfPlayers.poll();
			System.out.println("Player to make a move is - "+currentPlayer.name);
			
			int numberOnDice = dice.diceRoll();
			
			if((currentPlayer.pos + numberOnDice) <= size) {
				currentPlayer.pos += numberOnDice;
				System.out.println(currentPlayer.name+":"+currentPlayer.pos);
			}
			else if((currentPlayer.pos + numberOnDice) > size) {
				listOfPlayers.add(currentPlayer);
				System.out.println(currentPlayer.name+":"+currentPlayer.pos);
				continue;
			}
			
			if(currentPlayer.pos==size) {
				System.out.println(currentPlayer.name+" has completed the game and finish at position "+position);
				position++;
			}else {
				listOfPlayers.add(currentPlayer);
			}
			
			listOfSnakes.forEach(x -> {
				if(x.startPoint == currentPlayer.pos) {
					System.out.println(currentPlayer.name+" previous position before getting bitten was "+currentPlayer.pos);
					currentPlayer.pos = x.endPoint;
					System.out.println("Player "+currentPlayer.name+" is bitten by a snake -"+currentPlayer.pos);
				}
			});
			listOfLadders.forEach(x -> {
				if(x.startPoint == currentPlayer.pos) {
					System.out.println(currentPlayer.name+" previous position was "+currentPlayer.pos);
					currentPlayer.pos = x.endPoint;
					System.out.println("Player "+currentPlayer.name+" has jumped up by ladder -"+ currentPlayer.pos);
				}
			});
			
		}
	}

}
