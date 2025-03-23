package DuoCardGame;

import java.util.ArrayList;

import Exceptions.DrawPileIsEmptyException;

public class Player 
{
  private String name;
  private Hand hand;
  private Integer score;
  private Boolean isValidPlayer = false; 

  //Default Constructor
  public Player() 
  {
    this.name = "";
    this.hand = new Hand();
    this.score = 0;
  }

  //Full Constructor
  public Player(String name)
   {
    this.name = name;
    this.hand = new Hand();
    this.score = 0;
    this.isValidPlayer = true;
  }

  //Copy Constructor
  public Player(Player player) 
  {
    this.name = player.name;
    this.hand = new Hand(player.hand);
    this.score = player.score;
    this.isValidPlayer = player.isValidPlayer;
  }

  //Getters and Setters
  public String getName() 
  {
    return name;
  }

  public Hand getHand() 
  {
    return new Hand(hand);
  }
  
  public Integer getScore() 
  {
    return score;
  }

  public Boolean getIsValidPlayer() 
  {
    return isValidPlayer;
  }

  public void setName(String name) 
  {
    this.name = name;
  }

  public void setHand(Hand hand)
  {
    this.hand = hand;
  }

  public void setScore(Integer score) 
  {
    this.score = score;
  }

  //Methods
  public void drawCard(Card card) // bu ve alttaki eğer randomize eklemezsek tek private method eklenebilir
  {
    if (!card.getIsCardValid()) 
    {
      throw new IllegalArgumentException("Card is not valid");
    }
      hand.addCard(card);
  }

  public void drawRandomCard(Card card) 
  {
    if (!card.getIsCardValid()) 
    {
      throw new IllegalArgumentException("Card is not valid");
    }
      hand.addCard(card);
  }

  public boolean isHandEmpty() 
  {
    return hand.isEmpty();
  }

  public PlayerMove playTurn(Card topCard, DrawPile drawPile) 
  {
    if (!topCard.getIsCardValid()) 
    {
        throw new IllegalArgumentException("Card is not valid");
    }
    
    ArrayList<Card> playableCards = hand.getPlayableCards(topCard);

    Card drawnCard = null;

    if (playableCards.isEmpty()) 
    {
      drawnCard = handleDrawCard(topCard, drawPile);
    }
    
    playableCards = hand.getPlayableCards(topCard);

    if (playableCards.isEmpty()) 
    {
      return new PlayerMove(this, null, drawnCard);
    }

    Card cardToPlay = selectCardToPlay(topCard, playableCards);
    hand.remove(cardToPlay);

    return new PlayerMove(this, cardToPlay, drawnCard);
  }

  private Card handleDrawCard(Card topCard, DrawPile drawPile) 
  {
    try 
    {
        Card drawnCard = drawPile.drawCard();
        if (!drawnCard.getIsCardValid()) 
        {
            throw new IllegalArgumentException("Drawn card is not valid");
        }
        if (drawnCard.isPlayable(topCard)) 
        {
          hand.addCard(drawnCard);
          return drawnCard;
        } else 
        {
            hand.addCard(drawnCard);
            return null;
        }
    } catch (DrawPileIsEmptyException e) 
    {
        throw new IllegalStateException("Draw pile is empty, cannot draw a card", e);
    }
  }

  private Card selectCardToPlay(Card topCard, ArrayList<Card> playableCards) 
  {
    ArrayList<Card> colorMatch = new ArrayList<>();
    ArrayList<Card> valueMatch = new ArrayList<>();
    ArrayList<Card> wildCards = new ArrayList<>();
    
    // Categorize playable cards
    for (Card card : playableCards) 
    {
        if (isActionCard(card)) 
        {
        ActionCard actionCard = (ActionCard) card;

        if (actionCard.isWild()) 
        {
            wildCards.add(card);
        } 
      }
      else 
        {
            if (card.getColor().equals(topCard.getColor())) 
            {
                colorMatch.add(card);
            }
            if (isNumberCard(topCard) && isNumberCard(card)) 
            {
                NumberCard topNumber = (NumberCard) topCard;
                NumberCard currentNumber = (NumberCard) card;
                if (currentNumber.getCardValue() == topNumber.getCardValue()) 
                {
                    valueMatch.add(card);
                }
            } else if (isActionCard(topCard) && isActionCard(card)) 
            {
                ActionCard topAction = (ActionCard) topCard;
                ActionCard currentAction = (ActionCard) card;
                if (currentAction.getType() == topAction.getType()) 
                {
                    valueMatch.add(card);
                }
            }
        }
    }
    
    // Build a list of options based on available categories.
    ArrayList<String> options = new ArrayList<>();
    if (!colorMatch.isEmpty()) options.add("color");
    if (!valueMatch.isEmpty()) options.add("value");
    if (!wildCards.isEmpty()) options.add("wild");
    
    // Randomly choose one option.
    int optionIndex = (int) (Math.random() * options.size());
    String chosenOption = options.get(optionIndex);
    
    switch (chosenOption) 
    {
        case "color":
            return getHighestScoreCard(colorMatch);
        case "value":
            return getRandomCard(valueMatch);
        case "wild":
            return getRandomCard(wildCards);
        default:
            return null;
    }
  }

  private Card getHighestScoreCard(ArrayList<Card> cards) 
  {
    Card highest = cards.get(0);
    for (Card card : cards) {
        if (card.getCardScore() > highest.getCardScore()) {
            highest = card;
        }
    }
    return highest;
  }

  private Card getRandomCard(ArrayList<Card> cards) 
  {
    int randomIndex = (int) (Math.random() * cards.size());
    return cards.get(randomIndex);
  }

  private Boolean isActionCard(Card card)  
  {
    return card instanceof ActionCard;
  }

  private Boolean isNumberCard(Card card) 
  {
    return card instanceof NumberCard;
  }

}
