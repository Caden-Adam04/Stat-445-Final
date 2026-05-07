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
