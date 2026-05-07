/*
* CS 120 Final
* Cam Saeger
* Ayden Vang
* 5/8/2026
* Blackjack
*/

// Might have to add Deck class


import java.util.Random;
import java.util.Scanner;

public class BlackjackFinal {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Welcome to the Blackjack Table!");
        System.out.print("How much money do you want to bring to the table? ");
        int money = in.nextInt();
        // Validating starting money
        while(money < 1) {
            System.out.print("Starting balance must be at least 1. Enter starting balance again: ");
            money = in.nextInt();
        }

        while (money>0) {
            System.out.printf("\n You currently have $%d", money);

            // Validating Bet
            System.out.println("How much do you want to bet?");
            int bet = in.nextInt();
            while (bet < 1 || bet > money) {
                System.out.printf("Best must be between 1 and %d. Enter bet again", money);
                bet = in.nextInt();
            }
        
            // Create and shuffle deck
            Deck deck = new Deck();

            // Deal hands
            Card[] playerHand = new Card[2];
            playerHand[0] = deck.draw();
            playerHand[1] = deck.draw();

            Card[] dealerHand = new Card[2];
            dealerHand[0] = deck.draw();
            dealerHand[1] = deck.draw();

            System.out.print("\nYour hand: ");
            printHand(playerHand);
            System.out.printf("Total: %d", calculateHandValue(playerHand));

            System.out.printf("Dealer shows: ", dealerHand[0]);

            // Player Turn
            boolean playerBust = false;
            while (askHitOrStay()) {
                playerHand = addCard(playerHand, deck);
                System.out.print("Your hand: ");
                printHand(playerHand);
                int total = calculateHandValue(playerHand);
                System.out.printf("Total: %d", total);

                if (total > 21) {
                    System.out.println("You Busted!");
                    System.out.println("Dealer Wins!");
                    playerBust = true;
                    break;
                }
            }

            //Dealer Turn
            boolean dealerBust = false;
            if (!playerBust) {
                System.out.print("\n Dealer's Hand: ");
                printHand(dealerHand);
                System.out.printf("Total: %d", calculateHandValue(dealerHand));

                while (calculateHandValue(dealerHand) < 17) {
                    dealerHand = addCard(dealerHand, deck);
                    System.out.print("Dealer Hits: ");
                    printHand(dealerHand);
                    System.out.printf("Total: %d", calculateHandValue(dealerHand));
                }

                if (calculateHandValue(dealerHand) > 21) {
                    System.out.println("Dealer Busts!");
                    System.out.println("You win!!!!!!");
                    dealerBust = true;
                }
            }

            // Who wins
            int playerTotal = calculateHandValue(playerHand);
            int dealerTotal = calculateHandValue(dealerHand);

            if (playerBust) {
                System.out.printf("You lose $%d ", bet);
                money -= bet;      
            }
            else if (dealerBust) {
                System.out.println("You win $%d", bet);
                money += bet;   
            }
            else if (playerTotal > dealerTotal) {
                System.out.println("You win $%d", bet);
                money += bet;
            }
            else if (playerTotal < dealerTotal) {
                System.out.printf("You lose $%d ", bet);
                money -= bet;   
            }
            else {
                System.out.println("Push, no money won or lost");
            }
            if (money <= 0) {
                System.out.println("You ran out of money....");
                break;
            }

            // Validate Play another hand
            System.out.print("Do you want to play another hand? (1 = yes, 2 = no): ");
            int again = in.nextInt();
            while (again !=1 && again != 2) {
                System.out.print("Invalid Choice. Enter 1 to play or 2 to stop: ");
                again = in.nextInt();
            }

            if (again == 2) {
                break;
            }
            
            System.out.println("Thanks for playing!");


        }



        
        int playerTotal = 0;
        int dealerTotal = 0;
        
        Card [] hand = new Card[2]; 
        hand[0] = new Card();  
        hand[1] = new Card();

      
    }
    
    public static boolean askHitOrStay() {
        Scanner in = new Scanner(System.in);
        System.out.print("Do you want to hit (1) or stay (2)?  ");
        int hitOrStay = in.nextInt();
        while(hitOrStay < 1 || hitOrStay > 2) {
            System.out.print("Do you want to hit (1) or stay (2)?  ");
            hitOrStay = in.nextInt();
        }
        return hitOrStay == 1;
    }
    
    public static Card [] addCard(Card [] hand) {
        Card [] temp = new Card[hand.length + 1];
        for(int i = 0; i < hand.length; i++) {
            temp[i] = hand[i];
        }
    }    
    public static int calculateHandValue(Card [] hand) {
      int handValue = 0;
      int numAces = 0; 
      for(int i = 0; i < hand.length; i++) {
          handValue += hand[i].getValue(false);
          if(hand[i].getRank() == 14) {
              numAces++;
          }
      }
      while(numAces > 0 && handValue > 21) {
            handValue -= 10;
            numAces --;
       }
        return handValue;
    }
    
    public static void printHand(Card [] hand) {
        for(int i = 0; i < hand.length; i++) {
            System.out.printf("%s ", hand[i]);
        }
    }
    
    

    
}
