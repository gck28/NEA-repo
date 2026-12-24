package com.example.nea;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Card {
    //parameters belonging to each card
    int number;
    String suit;
    int value;
    String colour;
    Image card_front;
    Image card_back = new Image(new FileInputStream("Assets/Cards/back_of_card.png"));
    ImageView card_image_view;
    int x_coordinate = 997;
    int y_coordinate = 60;

    // set the parameters for each card
    public Card(int number, String suit, int value, String colour, Image card_image) throws FileNotFoundException {
        this.number = number;
        this.suit = suit;
        this.value = value;
        this.colour = colour;
        this.card_front = card_image;
        this.card_image_view = new ImageView(card_back);
    }
}
