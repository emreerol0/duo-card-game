package DuoCardGame;

public class DiscardPile extends Deck {


  // Burayı bilemedim ??????????????????????????
  // deck kendi constructorunda init i otomatik olarak çağırdığı için bu ve diğer pile da 109 kartla oluşuyo. 
  // bu yüzden clear atılıyo burda.
  public DiscardPile() {
    super(); // calls initDeck() from Deck
    // Clear the deck so that the draw pile is initially empty.
    getDeck().clear();
}

    /**
     * Adds a card to the discard pile.
     *
     * @param card the card to be discarded.
     */
    public void discardCard(Card card) {
        getDeck().push(card);
    }

    /**
     * Returns the top card of the discard pile without removing it.
     * If the discard pile is empty, throws an exception.
     *
     * @return the top card.
     * @throws IllegalStateException if the discard pile is empty.
     */
    public Card getTopCard() {
        if (isEmpty()) {
            throw new IllegalStateException("Discard pile is empty.");
        }
        return getDeck().peek();
    }
}
