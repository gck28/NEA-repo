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
    ImageView card_image;
    ImageView card_back = new ImageView(new Image(new FileInputStream("Assets/Cards/back_of_card.png")));
    int x_coordinate = 997;
    int y_coordinate = 60;

    // set the parameters for each card
    public Card(int number, String suit, int value, String colour, ImageView card_image) throws FileNotFoundException {
        this.number = number;
        this.suit = suit;
        this.value = value;
        this.colour = colour;
        this.card_image = card_image;
    }
}
