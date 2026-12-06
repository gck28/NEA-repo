package com.example.nea;

import javafx.animation.AnimationTimer;
import javafx.animation.SequentialTransition;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import java.io.IOException;
import java.util.*;

// create an inherited class of hand for blackjack, with functions to calculate the total
class BlackjackHand extends Hand {
    public BlackjackHand(int hand_x_pos) {
        super(hand_x_pos);
    }

    // find total of the hand
    public void find_total(){
        assert hand != null;
        total = 0;
        ace_count = 0;
        for (Card card : hand) {
            total += card.value;

            // if the number is 1, then an ace is in the deck, so increment ace_count and add 1 to total
            if (card.number == 1){
                ace_count += 1;
                total += 1; // now value of ace is 11
            }
        }

        total = ace_correction();

        // determine if hand is still in or not
        if (total > 21){
            hand_in = false;
            System.out.println("bust");
        }

        else if (total == 21){
            hand_in = false;
            System.out.println("Blackjack");
        }
    }

    // checks to see if the ace can be 11 instead of 1
    public int ace_correction(){
        for (int i = 0; i < ace_count; i++) {
            if (total > 21){
                total -= 10;
            }
        }
        return total;
    }

}

public class Blackjack extends CardGames {
    public Blackjack(Main main){
        super(main);
    }

    BlackjackHand player_hand;
    BlackjackHand bot1_hand;
    BlackjackHand bot2_hand;
    BlackjackHand house_hand;

    Boolean player_moved = true;

    @Override
    public void playGame() throws IOException, InterruptedException {
        super.playGame();

        // three players, player + 2 bots
        player_hand = new BlackjackHand(337);
        bot1_hand = new BlackjackHand(577);
        bot2_hand = new BlackjackHand(817);

        // deal each 2 cards
        for (int i = 0; i < 2; i++) {
            move_deal_card(player_hand);
            System.out.println("Dealt to player");
            System.out.println(player_hand.total);
            move_deal_card(bot1_hand);
            System.out.println("Dealt to bot1");
            System.out.println(bot1_hand.total);
            move_deal_card(bot2_hand);
            System.out.println("Dealt to bot2");
            System.out.println(bot2_hand.total);
        }
        player_moved = false;
        scene.setOnKeyPressed(this::move_made);

        // timer to execute the game
        AnimationTimer main_timer = new AnimationTimer() {
            @Override
            public void handle(long l) {
                if (player_hand.hand_in){ // if the player has made a move then force bots to move
                    if (player_moved){
                        player_moved = false; // lock player movements so that they can only move after bots have moved
                        bot_moves();
                    }
                } else{
                    bot_moves();
                }
            }
        };
        main_timer.start();


    }

    //TODO bot move, create a dictionary with totals and probability of a hit, which decides what the bot will do, then deal the card.

    // deal to player if they press h
    private void move_made(KeyEvent event){
        if ((event.getCode() == KeyCode.H) && (player_moved == false)){
            move_deal_card(player_hand);
            System.out.println("Dealt to player");
            System.out.println(player_hand.total);
        } else if (event.getCode() == KeyCode.S){
            player_hand.hand_in = false;
        }

        player_moved = true;
    }

    // move bots after the player has moved
    private void bot_moves() {
            if (bot1_hand.hand_in){
                move_deal_card(bot1_hand);
                System.out.println("Dealt to bot1");
                System.out.println(bot1_hand.total);
            }
            if (bot2_hand.hand_in){
                move_deal_card(bot2_hand);
                System.out.println("Dealt to bot2");
                System.out.println(bot2_hand.total);
            }
    }


    @Override
    public void move_deal_card(Hand hand) {
        BlackjackHand blackjackHand = (BlackjackHand) hand;
        Card card = card_deck.dealCard();

        ImageView card_image_view = new ImageView(card.card_back.getImage());
        card_image_view.setX(card.x_coordinate);
        card_image_view.setY(card.y_coordinate);
        card_image_view.setPreserveRatio(true);
        card_image_view.setFitWidth(75);

        root.getChildren().add(card_image_view);
        card_image_view.toFront();

        move_card(card_image_view, hand.hand_x_pos+hand.hand.size()*15, 400);
        flip_card(card_image_view, card.card_image);

        if (!is_transitioning){
            playTransition();
        }

        hand.hand.add(card);

        blackjackHand.find_total();
    }
}
