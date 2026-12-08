package _203Advance;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {
	public static void main(String[] args) {
//		List<Card> deck=Card.getStandardDeck();
//		Card.printDeck(deck);

		Card[] cardArray = new Card[13];
		Card aceOfHearts = Card.getFaceCard(Card.Suit.HEART, 'A');
		Arrays.fill(cardArray, aceOfHearts);
		Card.printDeck(Arrays.asList(cardArray), "Aces of Hearts", 1);

		List<Card> cards = new ArrayList<Card>(52);
		Collections.fill(cards, aceOfHearts);
		System.out.println(cards);
		System.out.println("cards.size()= " + cards.size());

		List<Card> acesOfHearts = Collections.nCopies(13, aceOfHearts);
		Card.printDeck(acesOfHearts, "Ace of Hearts", 1);

		Card kingOfClubs = Card.getFaceCard(Card.Suit.CLUB, 'K');
		List<Card> kingSOfClubs = Collections.nCopies(13, kingOfClubs);
		Card.printDeck(kingSOfClubs, "Ace of Hearts", 1);

		Collections.addAll(cards, cardArray);
		Card.printDeck(cards, "Card collection with Aces added", 1);
		;

		Collections.copy(cards, kingSOfClubs);
		Card.printDeck(cards, "Card Collection with Kings Copied", 1);

		cards = List.copyOf(kingSOfClubs);
		Card.printDeck(cards, "List Copy of Kings", 1);

		List<Card> deck = Card.getStandardDeck();
		Card.printDeck(deck);
		Collections.shuffle(deck);
		Card.printDeck(deck, "Shuffle deck", 4);
		
		Collections.reverse(deck);
		Card.printDeck(deck,"Reversed Deck of cards",4);
		
		

	}
}
