
import java.util.ArrayList;

public class CardGame
	{
	
		 public ArrayList<Card> dealer;
		 public ArrayList<Card> player;


		public static void main(String[] args)
			{
			//ask if want to play game,  read input,  if N then exit, else play game
				System.out.println("How about a nice game of War?, press 1 for Y, 2 for N");
			//read input
			// if 1 then play game, create game
	

			}
		
		public CardGame() {
			dealer = new ArrayList<Card>();
			player = new ArrayList<Card>();
			
			//create deck of cards and shuffle
			Deck.fillDeck();
			Deck.shuffle();
			
		}
		
		public void playWar() {
			
			CardGame warGame = new CardGame();
			
			//play each round
		}
		
		public void dealCards() {
			// deal cards into dealer and player
		}
		
		//flipCards
		
		

	}
