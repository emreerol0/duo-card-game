package DuoCardGame.Deck;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

import DuoCardGame.Card.*;

import Exceptions.DrawPileIsEmptyException;

public class DrawPile extends Deck {
  // Burayı bilemedim ??????????????????????????
  // deck kendi constructorunda init i otomatik olarak çağırdığı için bu ve diğer pile da 109 kartla oluşuyo. 
  // bu yüzden clear atılıyo burda.
    public DrawPile() {
        super(); // calls initDeck() from Deck
        // Clear the deck so that the draw pile is initially empty.
        getDeck().clear();
    }

    public DrawPile(Stack<Card> deck) {
        super(deck);
    }

    /**
     * Draws a card from the top of the draw pile.
     * If the draw pile is empty, throws an exception.
     *
     * @return the drawn card.
     * @throws DrawPileIsEmptyException if the draw pile is empty.
     */
    public Card drawCard() throws DrawPileIsEmptyException {
        if (isEmpty()) {
            throw new DrawPileIsEmptyException("Draw pile is empty. Cannot draw a card.");
        }
        return getDeck().pop();
    }

    /**
     * Replenishes the draw pile using cards from the discard pile, leaving the top card intact.
     *
     * @param discardPile the discard pile from which to replenish the draw pile.
     * @throws IllegalStateException if there are not enough cards in the discard pile.
     */
    public void replenishDrawPile(DiscardPile discardPile) {
        if (discardPile.size() <= 1) {
            throw new IllegalStateException("Not enough cards in the discard pile to replenish the draw pile.");
        }

        resetChosenColors(discardPile);
        // Temporarily remove the top card to keep it in the discard pile.
        Card topCard = discardPile.getDeck().pop();
        // Gather the remaining cards.
        List<Card> newDrawCards = new ArrayList<>(discardPile.getDeck());
        // Clear the discard pile.
        discardPile.getDeck().clear();
        // Put the top card back.
        discardPile.getDeck().push(topCard);
        // Shuffle the new draw cards.
        Collections.shuffle(newDrawCards);
        // Add the shuffled cards to this draw pile.
        getDeck().addAll(newDrawCards);
    }

    public void resetChosenColors(DiscardPile discardPile) {
        for (Card card: discardPile.getDeck()) {
            if (card instanceof ShuffleHandsCard) {
                ((ShuffleHandsCard)card).setChosenColor(null);
            }
            if (card instanceof WildCard) {
                ((WildCard)card).setChosenColor(null);
            }
            if (card instanceof WildDrawFourCard) {
                ((WildDrawFourCard)card).setChosenColor(null);
            }
        }
    }
}
