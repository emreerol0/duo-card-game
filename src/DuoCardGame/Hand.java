package DuoCardGame;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class Hand {
    private ArrayList<Card> cards;  
    private Boolean isValidHand = false; // isValidHand is not used in the code, so it should be removed

    // Default constructor
    public Hand() 
    {
        this.cards = new ArrayList<>();
    }

    // Full constructor
    public Hand(ArrayList<Card> cards) 
    {
        this.cards = cards;
        this.isValidHand = true;
    }

    // Copy constructor
    public Hand(Hand hand) 
    {
        this.cards = new ArrayList<>(hand.cards);
        this.isValidHand = hand.isValidHand;
    }
    // Getters and Setters
    public ArrayList<Card> getCards() 
    {
        return new ArrayList<>(cards);
    }
    
    public void setCards(ArrayList<Card> cards) 
    {
        this.cards = cards;
    }

    public Boolean getIsValidHand() 
    {
        return isValidHand;
    }

    public void setIsValidHand(Boolean isValidHand) 
    {
        this.isValidHand = isValidHand;
    }

    // Methods
    public Integer getScore() 
    {
        return cards.stream().mapToInt(Card::getScore).sum();
    }
    
    public ArrayList<Card> getPlayableCards(Card topCard) 
    {
        return cards.stream().filter(card -> card.isPlayable(topCard)).collect(Collectors.toCollection(ArrayList::new));
    }

    public void remove(Card card) 
    {
        cards.remove(card);
    }

    public void addCard(Card card) 
    {
        cards.add(card);
    }

    public boolean isEmpty() 
    {
        return cards.isEmpty();
    }
}