package com.example.nea;

import javafx.animation.AnimationTimer;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import java.io.IOException;
import java.util.*;

// create an inherited class of hand for blackjack, with functions to calculate the total
class BlackjackHand extends Hand {
    public BlackjackHand(int hand_x_pos, int hand_y_pos) {
        super(hand_x_pos, hand_y_pos);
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

    AnimationTimer main_timer;
    Boolean player_move = false;

    @Override
    public void playGame() throws IOException, InterruptedException {
        super.playGame();

        // three players, player + 2 bots
        player_hand = new BlackjackHand(337, 400);
        bot1_hand = new BlackjackHand(577, 400);
        bot2_hand = new BlackjackHand(817, 400);
        house_hand = new BlackjackHand(547, 120);

        // deal house cards
        move_deal_card(house_hand);
        super.move_deal_card(house_hand);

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


        player_move = true;

        scene.setOnKeyPressed(this::move_made);

        // timer to execute the game
        main_timer = new AnimationTimer() {
            @Override
            public void handle(long l) {
                if (player_hand.hand_in || bot1_hand.hand_in || bot2_hand.hand_in){
                    if (player_hand.hand_in){
                        if (!player_move){
                            bot_moves(bot1_hand);
                            bot_moves(bot2_hand);
                            player_move = true;
                        }
                    } else {
                        bot_moves(bot1_hand);
                        bot_moves(bot2_hand);
                    }
                } else {
                    this.stop();
                    System.out.println("All are bust or stood");
                    flip_card(house_hand.hand.getLast());
                }
            }
        };
        main_timer.start();
    }

    //TODO bot move, create a dictionary with totals and probability of a hit, which decides what the bot will do, then deal the card.


    // deal to player if they press h
    private void move_made(KeyEvent event){
        if ((event.getCode() == KeyCode.H) && (player_move == true) && !is_transitioning && player_hand.hand_in){
            move_deal_card(player_hand);
            System.out.println("Dealt to player");
            System.out.println(player_hand.total);
            player_move = false;
        } else if (event.getCode() == KeyCode.S){
            player_hand.hand_in = false;
        }
    }

    // move bots after the player has moved
    private void bot_moves(Hand bot) {
        // create probabilities for game
        Map<Integer, Double> bustProbabilities = new HashMap<>();

        bustProbabilities.put(2, 0.0);
        bustProbabilities.put(3, 0.0);
        bustProbabilities.put(4, 0.0);
        bustProbabilities.put(5, 0.0);
        bustProbabilities.put(6, 0.0);
        bustProbabilities.put(7, 0.0);
        bustProbabilities.put(8, 0.0);
        bustProbabilities.put(9, 0.0);
        bustProbabilities.put(10, 0.0);
        bustProbabilities.put(11, 0.0);
        bustProbabilities.put(12, 0.3077);
        bustProbabilities.put(13, 0.3846);
        bustProbabilities.put(14, 0.4615);
        bustProbabilities.put(15, 0.5385);
        bustProbabilities.put(16, 0.6154);
        bustProbabilities.put(17, 0.6923);
        bustProbabilities.put(18, 0.7692);
        bustProbabilities.put(19, 0.8462);
        bustProbabilities.put(20, 0.9231);

        if (bot.hand_in){
            double hit = Math.random()*1;
            if (hit > bustProbabilities.get(bot.total)){
                move_deal_card(bot);
                System.out.println("Dealt to bot");
                System.out.println(bot.total);
            } else {
                System.out.println("bot has stand");
                bot.hand_in = false;
            }
        }
    }

    // override move_deal_card so that total gets re-calculated after every move
    @Override
    public void move_deal_card(Hand hand) {
        // create a blackjack hand
        BlackjackHand blackjackHand = (BlackjackHand) hand;
        Card card = card_deck.dealCard();

        ImageView card_image_view = card.card_image_view;
        card_image_view.setX(card.x_coordinate);
        card_image_view.setY(card.y_coordinate);
        card_image_view.setPreserveRatio(true);
        card_image_view.setFitWidth(75);

        root.getChildren().add(card_image_view);
        card_image_view.toFront();

        move_card(card_image_view, hand.hand_x_pos+hand.hand.size()*15, hand.hand_y_pos);

        // flip card as well
        flip_card(card);

        if (!is_transitioning){
            playTransition();
        }

        hand.hand.add(card);

        // find the new total after dealing another card
        blackjackHand.find_total();
    }
}
