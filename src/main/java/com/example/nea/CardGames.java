package com.example.nea;

import javafx.animation.*;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Queue;

class CardGames {
    Main main;

    Pane root;
    Scene scene;

    Button startGame;

    ImageView card_back;
    CardDeck card_deck;

    boolean is_transitioning;
    Queue<SequentialTransition> transitions_queue;


    // default game function which loads into the start screen for each minigame
    public CardGames(Main main){
        this.main = main;

        root = new Pane();
        scene = new Scene(root, main.width, main.height);

        startGame = new Button("Press to start game");
        startGame.setOnAction(event -> {
            try {
                playGame();
            } catch (IOException | InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        root.getChildren().addAll(startGame);

        main.switchScene(scene);
    }

    // the code for the minigame which is @Override
    public void playGame() throws IOException, InterruptedException {
        root.getChildren().clear();
        // create a queue and boolean lock for transitions
        transitions_queue = new ArrayDeque<>();
        is_transitioning = false;

        // create a card deck for the games which have cards
        card_deck = new CardDeck();

        // create the background
        Background bg = new Background(main, "Assets/card_game_tilemap.txt");

        // create the card back that is shown at the top right where cards are dealt from
        card_back = new ImageView(new Image(new FileInputStream("Assets/Cards/back_of_card.png")));
        card_back.setPreserveRatio(true);
        card_back.setFitWidth(75);
        card_back.setX(card_deck.deck.getFirst().x_coordinate);
        card_back.setY(card_deck.deck.getFirst().y_coordinate);

        root.getChildren().addAll(bg.canvas, card_back);        // add background and card back to the root
    }

    public void move_deal_card(Hand hand) {

        Card card = card_deck.dealCard();

        ImageView card_image_view = new ImageView(card.card_back);
        card.card_image_view = card_image_view;

        card_image_view.setX(card.x_coordinate);
        card_image_view.setY(card.y_coordinate);
        card_image_view.setPreserveRatio(true);
        card_image_view.setFitWidth(75);

        root.getChildren().add(card_image_view);
        card_image_view.toFront();

        move_card(card_image_view, hand.hand_x_pos+hand.hand.size()*15, hand.hand_y_pos);

        hand.hand.add(card);
    }

    // play a transition
    public void playTransition(){
        if (transitions_queue.isEmpty()){
            is_transitioning = false;
        } else{
            is_transitioning = true;
            SequentialTransition transition = transitions_queue.poll();
            assert transition != null;
            transition.setOnFinished(event -> {
                playTransition();
            });
            transition.play();
        }

    }

    // flip the card
    public void flip_card(Card card) {
        ImageView card_image_view = card.card_image_view;
        ScaleTransition squash = new ScaleTransition(Duration.seconds(0.25), card_image_view);
        squash.setToX(0);
        squash.setOnFinished(event -> {
            card_image_view.setImage(card.card_front);
        });
        ScaleTransition stretch = new ScaleTransition(Duration.millis(0.25), card_image_view);
        stretch.setToX(1);

        SequentialTransition squash_stretch = new SequentialTransition(squash, stretch);

        transitions_queue.add(squash_stretch);

        if (!is_transitioning) {
            playTransition();
        }
    }

    // move card
    public void move_card(ImageView card_image, int x, int y){
        TranslateTransition move = new TranslateTransition(Duration.seconds(1), card_image);
        move.setToX(x - card_deck.deck.getFirst().x_coordinate);
        move.setToY(y - card_deck.deck.getFirst().y_coordinate);

        transitions_queue.add(new SequentialTransition(move));

        if (!is_transitioning){
            playTransition();
        }
    }
}
