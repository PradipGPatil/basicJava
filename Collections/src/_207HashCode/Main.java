package _207HashCode;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
	
	public static void main(String[] args) {
		String aText="Hello";
		String bText="Hello";
		String cText=String.join("l", "He","lo");
		String dText="He".concat("llo");
		String eText="hello";
		
		List<String> hellos=Arrays.asList(aText,bText,cText,dText,eText);
		
		hellos.forEach(s->System.out.println(s + ": "+s.hashCode()));
		
		// so checking the equality , java does not care whether they have different object in memory 
		// while checking equality String. i check character of 1 instace to another instache while checking qualtity of instace
		
		
		// java allow to pass collection in constructor.so check the 
		Set<String> myset=new HashSet<>(hellos);
		System.out.println("myse = "+myset);
		System.out.println("# of elements = "+ myset.size());
		
		for(String setValue: myset) {
			System.out.print(setValue + ": ");
			for(int i=0;i<hellos.size();i++) {
				if(setValue==hellos.get(i)) {
					System.out.print(i+ ", ");
				}
			}
			System.out.println(" ");
		}
		
		PlayingCard aceOfHeart=new PlayingCard("Hearts", "Ace");
		PlayingCard kingOfClub=new PlayingCard("Club", "King");
		PlayingCard queenSpade=new PlayingCard("Spade", "queen");
		
		List<PlayingCard> cards=Arrays.asList(aceOfHeart,kingOfClub,queenSpade);
		cards.forEach(s->System.out.println(s + ": "+s.hashCode()));
		
		Set<PlayingCard> deck=new HashSet<PlayingCard>();
		for(PlayingCard c: cards) {	// add method on any collection return true if any element is added
			if(!deck.add(c)) {
				System.out.println("Found a duplicate for "+c);
			}
		}
		System.out.println(deck);	// element are not garended to be added in squence
	}

}
