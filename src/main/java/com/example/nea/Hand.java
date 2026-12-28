package com.example.nea;

import java.util.ArrayList;

public class Hand {
    ArrayList<Card> hand;
    boolean hand_in;
    int total = 0;
    int ace_count = 0;
    int hand_x_pos;
    int hand_y_pos;

    public Hand(int hand_x_pos, int hand_y_pos){
        this.hand_x_pos = hand_x_pos;
        this.hand_y_pos = hand_y_pos;
        hand = new ArrayList<>();
        hand_in = true;
    }
}