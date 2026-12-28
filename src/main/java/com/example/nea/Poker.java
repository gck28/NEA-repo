package com.example.nea;

import java.io.IOException;
import java.util.ArrayList;

public class Poker extends CardGames {

    public Poker(Main main) {
        super(main);
    }


    Hand player_pocket;
    Hand bot1_pocket;
    Hand bot2_pocket;

    Hand community;

    public ArrayList<Hand> five_card_evaluation(Hand pocket) {
        ArrayList<Hand> best_hand = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            System.out.println(pocket.hand.get(i));
        }

        return best_hand;
    }

    public void dealCommunity() {
        move_deal_card(community);
        flip_card(community.hand.getLast());
    }

    @Override
    public void playGame() throws IOException, InterruptedException {
        super.playGame();

        player_pocket = new Hand(337, 400);
        bot1_pocket = new Hand(577, 400);
        bot2_pocket = new Hand(817, 400);

        // pre-flop
        // deal two cards to each player
        for (int i = 0; i < 2; i++) {
            move_deal_card(player_pocket);
            move_deal_card(bot1_pocket);
            move_deal_card(bot2_pocket);
        }

        // flip the player cards
        flip_card(player_pocket.hand.getFirst());
        flip_card(player_pocket.hand.get(1));


        // first round of betting


        // deal flop
        for (int i = 0; i < 3; i++) {
            dealCommunity();
        }


        // second round of betting


        // deal turn
        dealCommunity();


        // third round of betting


        // deal river
        dealCommunity();


        // hand evaluation
    }
}

