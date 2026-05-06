/*
* CS 120 Final
* Cam Saeger
* Ayden Vang
* 5/8/2026
* Blackjack
*/
import java.util.Random;
import java.util.Scanner;

public class BlackjackFinal {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        String[] cards = {
            "2", "3", "4", "5", "6", "7", "8", "9", "10",
            "J", "Q", "K", "A"};

        int playerTotal = 0;
        int dealerTotal = 0;
        
        Card [] hand = new Card[2]; 
        hand[0] = new Card();  
        hand[1] = new Card();

      
