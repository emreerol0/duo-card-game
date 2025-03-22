package DuoCardGame;

public class Player 
{
  private String name;
  private Hand hand;
  private Integer score;
  private Boolean isValidPlayer = false; // isValidPlayer is not used in the code, so it should be removed

  // skorun playerda durmasına gerek olmayabilir bence direkt ScoreManager ele göre kendi de hesaplayabilir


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

  public void setIsValidPlayer(Boolean isValidPlayer) 
  {
    this.isValidPlayer = isValidPlayer;
  }

  //Methods
  public void drawCard(Card card) 
  {
    hand.addCard(card);
  }

  public void drawRandomCard(Card card) 
  {
    hand.addCard(card);
  }

  public Card playCard(Card card) 
  {
    hand.remove(card);
    return card;
  }

  public boolean isHandEmpty() 
  {
    return hand.isEmpty();
  }

}
