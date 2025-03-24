package DuoCardGame.Player;

import java.util.Stack;

import DuoCardGame.Deck.*;
import DuoCardGame.Card.*;
import DuoCardGame.Manager.TurnManager;
import DuoCardGame.Game.Round;

import Exceptions.DrawPileIsEmptyException;

public class Dealer {
  private final int NUMBER_OF_CARDS_TO_DEAL_PER_PLAYER = 7;

  private String playerName;
  private boolean isValid;

  public Dealer() {
    this.playerName = "";
    this.isValid = this.checkIsValid();
  }

  public Dealer(String playerName) {
    this.playerName = playerName;
    this.isValid = this.checkIsValid();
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
    int numOfPlayers = turnManager.getPlayerSize();
    int cardsToDeal = numOfPlayers * NUMBER_OF_CARDS_TO_DEAL_PER_PLAYER;

    Stack<Card> cards = deck.shuffle();
    
    while (cardsToDeal > 0) {
      Player currPlayer = turnManager.getCurrentAndAdvance();
      currPlayer.drawCard(cards.pop());
      cardsToDeal--;
    }

    return new DrawPile(cards);
  }

  // Draw the top card from the draw pile and start discard pile
  public DiscardPile startDiscardPile(Round round) throws DrawPileIsEmptyException {
    Deck drawPile = round.getDrawPile();
    Stack<Card> discardStack = new Stack<>();
    Card topCard;

    // Keep drawing until we get a valid starting card (not a Wild Draw Four)
    do {
        if (drawPile.isEmpty()) {
            throw new DrawPileIsEmptyException();
        }

        topCard = drawPile.getDeck().pop();

        if (topCard instanceof WildDrawFourCard) {
            // Put it back at the bottom of the draw pile
            discardStack.insertElementAt(topCard, 0);
            topCard = null;
        }
    } while (topCard == null);

    // Handle if it's another action card
    if (topCard.isActionCard()) {
      ActionCard card = (ActionCard)topCard;
      card.applyStartingEffect(round);
    } else {
      round.getTurnManager().advance();
    }

    discardStack.push(topCard);
    return new DiscardPile(discardStack);
  }

  public boolean isValid() {
    return this.isValid;
  }
  
  private boolean checkIsValid() {
    if (this.playerName == "") return false;

    return true;
  }

}
