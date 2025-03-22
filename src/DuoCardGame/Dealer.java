package DuoCardGame;

import java.util.Stack;

public class Dealer {
  private final int NUMBER_OF_CARDS_TO_DEAL_PER_PLAYER = 7;

  private String playerName;
  private boolean isValid;

  public Dealer() {
    this.playerName = "";
    this.isValid = false;
  }

  public Dealer(String playerName) {
    this.playerName = playerName;
  }

  public String getName() {
    return playerName;
  }

  public void setName(String name) {
    this.playerName = name;
  }

  // Shuffle the deck and give one card to each player until everyone has 7 cards
  // and then using the remaining cards create the draw pile
  public DrawPile dealCards(Deck deck, TurnManager turnManager) {
    int numOfPlayers = turnManager.size();
    int cardsToDeal = numOfPlayers * NUMBER_OF_CARDS_TO_DEAL_PER_PLAYER;

    Stack<Card> cards = deck.shuffle();
    
    while (cardsToDeal > 0) {
      Player currPlayer = turnManager.getNext();
      currPlayer.drawCard(cards.pop());
      cardsToDeal--;
    }

    return new DrawPile(cards);
  }

  // Draw the top card from the draw pile and start discard pile
  public DiscardPile startDiscardPile(Deck drawPile) {
    Stack<Card> discardPile = new Stack<>();
    discardPile.push(drawPile.getDeck().pop());
    return new DiscardPile(discardPile);
  }
}
