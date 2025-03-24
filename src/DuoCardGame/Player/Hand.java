package DuoCardGame.Player;

import java.util.ArrayList;
import java.util.stream.Collectors;

import DuoCardGame.Card.Card;
import DuoCardGame.Card.WildDrawFourCard;

public class Hand 
{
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
        return cards;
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
        return cards.stream().mapToInt(Card::getCardScore).sum();
    }

    public ArrayList<Card> getPlayableCardsRespectingRules(Card topCard) {
        ArrayList<Card> allPlayable = getPlayableCards(topCard);

        // Count non-WildDrawFour playable cards
        boolean hasNonWildDrawFour = allPlayable.stream()
            .anyMatch(card -> !(card instanceof WildDrawFourCard));

        if (hasNonWildDrawFour) {
            // Exclude WildDrawFourCards from result
            return allPlayable.stream()
                .filter(card -> !(card instanceof WildDrawFourCard))
                .collect(Collectors.toCollection(ArrayList::new));
        }

        return allPlayable; // only WildDrawFour is playable
    }

    public void remove(Card card) 
    {
        if (!card.getIsCardValid()) {
            throw new IllegalArgumentException("Card is not valid");
        }
        cards.remove(card);
    }
    public ArrayList<Card> removeAllCards() 
    {
        ArrayList<Card> removedCards = new ArrayList<>(cards);
        cards.clear();
        return removedCards;
    }

    public void addCard(Card card) 
    {
        if (!card.getIsCardValid()) {
            throw new IllegalArgumentException("Card is not valid");
        }
        cards.add(card);
    }

    public boolean isEmpty() 
    {
        return cards.isEmpty();
    }

    private ArrayList<Card> getPlayableCards(Card topCard) 
    {
        if (!topCard.getIsCardValid()) {
            throw new IllegalArgumentException("Card is not valid");
        }

        return cards.stream().filter(card -> card.isPlayable(topCard)).collect(Collectors.toCollection(ArrayList::new));
    }
}