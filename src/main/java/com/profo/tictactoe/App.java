package com.profo.tictactoe;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

/**
 * JavaFX App
 */
public class App extends Application {
    // Start new game with default player X
    private static Game game = new Game('X');
    private static GameBoard gameBoard = new GameBoard();;
    public static Button gameStartBtn = new Button("Start New Game");
    public static Label lblPlayer = new Label("Current Player: " + game.getCurrentPlayer());

    public static GameBoard getGameBoard() { return gameBoard; };

    @Override
    public void start(Stage stage) {

///////////////////////Start Scene initialization//////////////////////////        

        AnchorPane mp = new AnchorPane();
        Scene mScene = new Scene(mp, 530, 660);
        mScene.getStylesheets().add("styles.css");

        stage.setTitle("Tic Tac Toe");
        stage.setScene(mScene);
        stage.show();

///////////////////////End Scene initialization////////////////////////////
        
///////////////////////Start Main Scene//////////////////////////

        Label lblWelcome = new Label("Tic Tac Toe");
        lblWelcome.getStyleClass().add("bigtitle");
        lblPlayer.getStyleClass().add("smalltitle");

        AnchorPane.setLeftAnchor(lblWelcome, 20.0);
        AnchorPane.setTopAnchor(lblWelcome, 20.0);

        AnchorPane.setRightAnchor(lblPlayer, 20.0);
        AnchorPane.setTopAnchor(lblPlayer, 20.0);

        AnchorPane.setLeftAnchor(gameStartBtn, 180.0);
        AnchorPane.setTopAnchor(gameStartBtn, 75.0);

        // Set up game buttons
        AnchorPane.setLeftAnchor(gameBoard.tileOne.getTile(), 20.0);
        AnchorPane.setTopAnchor(gameBoard.tileOne.getTile(), 150.0);

        AnchorPane.setLeftAnchor(gameBoard.tileTwo.getTile(), 190.0);
        AnchorPane.setTopAnchor(gameBoard.tileTwo.getTile(), 150.0);

        AnchorPane.setLeftAnchor(gameBoard.tileThree.getTile(), 360.0);
        AnchorPane.setTopAnchor(gameBoard.tileThree.getTile(), 150.0);

        AnchorPane.setLeftAnchor(gameBoard.tileFour.getTile(), 20.0);
        AnchorPane.setTopAnchor(gameBoard.tileFour.getTile(), 320.0);

        AnchorPane.setLeftAnchor(gameBoard.tileFive.getTile(), 190.0);
        AnchorPane.setTopAnchor(gameBoard.tileFive.getTile(), 320.0);

        AnchorPane.setLeftAnchor(gameBoard.tileSix.getTile(), 360.0);
        AnchorPane.setTopAnchor(gameBoard.tileSix.getTile(), 320.0);

        AnchorPane.setLeftAnchor(gameBoard.tileSeven.getTile(), 20.0);
        AnchorPane.setTopAnchor(gameBoard.tileSeven.getTile(), 490.0);

        AnchorPane.setLeftAnchor(gameBoard.tileEight.getTile(), 190.0);
        AnchorPane.setTopAnchor(gameBoard.tileEight.getTile(), 490.0);

        AnchorPane.setLeftAnchor(gameBoard.tileNine.getTile(), 360.0);
        AnchorPane.setTopAnchor(gameBoard.tileNine.getTile(), 490.0);

        mp.getChildren().addAll(
                lblWelcome,
                lblPlayer,
                gameStartBtn,
                gameBoard.tileOne.getTile(),
                gameBoard.tileTwo.getTile(),
                gameBoard.tileThree.getTile(),
                gameBoard.tileFour.getTile(),
                gameBoard.tileFive.getTile(),
                gameBoard.tileSix.getTile(),
                gameBoard.tileSeven.getTile(),
                gameBoard.tileEight.getTile(),
                gameBoard.tileNine.getTile()
        );
        
///////////////////////End Main Scene//////////////////////////

/////////////////////// Button Listeners ///////////////

        gameStartBtn.setOnAction(ActionEvent -> {
            game.start();
        });

        gameBoard.tileOne.getTile().setOnAction(ActionEvent -> {
            if (!game.isStarted) return;

            GameTile tile = gameBoard.tileOne;
            tile.setValue(game.getCurrentPlayer());
            game.switchPlayer();
        });

        gameBoard.tileTwo.getTile().setOnAction(ActionEvent -> {
            if (!game.isStarted) return;

            GameTile tile = gameBoard.tileTwo;
            tile.setValue(game.getCurrentPlayer());
            game.switchPlayer();
        });

        gameBoard.tileThree.getTile().setOnAction(ActionEvent -> {
            if (!game.isStarted) return;

            GameTile tile = gameBoard.tileThree;
            tile.setValue(game.getCurrentPlayer());
            game.switchPlayer();
        });

        gameBoard.tileFour.getTile().setOnAction(ActionEvent -> {
            if (!game.isStarted) return;

            GameTile tile = gameBoard.tileFour;
            tile.setValue(game.getCurrentPlayer());
            game.switchPlayer();
        });

        gameBoard.tileFive.getTile().setOnAction(ActionEvent -> {
            if (!game.isStarted) return;

            GameTile tile = gameBoard.tileFive;
            tile.setValue(game.getCurrentPlayer());
            game.switchPlayer();
        });

        gameBoard.tileSix.getTile().setOnAction(ActionEvent -> {
            if (!game.isStarted) return;

            GameTile tile = gameBoard.tileSix;
            tile.setValue(game.getCurrentPlayer());
            game.switchPlayer();
        });

        gameBoard.tileSeven.getTile().setOnAction(ActionEvent -> {
            if (!game.isStarted) return;

            GameTile tile = gameBoard.tileSeven;
            tile.setValue(game.getCurrentPlayer());
            game.switchPlayer();
        });

        gameBoard.tileEight.getTile().setOnAction(ActionEvent -> {
            if (!game.isStarted) return;

            GameTile tile = gameBoard.tileEight;
            tile.setValue(game.getCurrentPlayer());
            game.switchPlayer();
        });

        gameBoard.tileNine.getTile().setOnAction(ActionEvent -> {
            if (!game.isStarted) return;

            GameTile tile = gameBoard.tileNine;
            tile.setValue(game.getCurrentPlayer());
            game.switchPlayer();
        });

/////////////////////// End Listeners /////////////////////////////

    }

    public static void main(String[] args) { launch(); }
}