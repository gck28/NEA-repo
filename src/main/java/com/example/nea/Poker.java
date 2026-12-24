package com.example.nea;

import java.io.IOException;

public class Poker extends CardGames {

    public Poker(Main main) {
        super(main);
    }


    Hand player_pocket;
    Hand bot1_pocket;
    Hand bot2_pocket;

    Hand community;

    @Override
    public void playGame() throws IOException, InterruptedException {
        super.playGame();

        player_pocket = new Hand(337, 400);
        bot1_pocket = new Hand(577, 400);
        bot2_pocket = new Hand(817, 400);

        move_deal_card(player_pocket);
        move_deal_card(bot1_pocket);
        move_deal_card(bot2_pocket);


        //flip_card(player_pocket.hand.get(0).card_image, card_back);


    }
}
