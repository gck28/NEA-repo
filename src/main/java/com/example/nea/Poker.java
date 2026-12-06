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

        flip_card(player_pocket.hand.get(0).card_image, card_back);


    }
}
