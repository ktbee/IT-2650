package com.profo.tictactoe;

import javafx.scene.control.Button;

public class GameBoard {
    public GameTile tileOne;
    public GameTile tileTwo;
    public GameTile tileThree;
    public GameTile tileFour;
    public GameTile tileFive;
    public GameTile tileSix;
    public GameTile tileSeven;
    public GameTile tileEight;
    public GameTile tileNine;
    public int numTilesSet = 0;

    GameBoard(){
        tileOne = new GameTile(new Button());
        tileTwo = new GameTile(new Button());
        tileThree = new GameTile(new Button());
        tileFour = new GameTile(new Button());
        tileFive = new GameTile(new Button());
        tileSix = new GameTile(new Button());
        tileSeven = new GameTile(new Button());
        tileEight = new GameTile(new Button());
        tileNine = new GameTile(new Button());
    }

    public void clearBoard(){
        updateTileCount("reset");

        tileOne.getTile().getStyleClass().remove("winner");
        tileOne.resetValue();

        tileTwo.getTile().getStyleClass().remove("winner");
        tileTwo.resetValue();

        tileThree.getTile().getStyleClass().remove("winner");
        tileThree.resetValue();

        tileFour.getTile().getStyleClass().remove("winner");
        tileFour.resetValue();

        tileFive.getTile().getStyleClass().remove("winner");
        tileFive.resetValue();

        tileSix.getTile().getStyleClass().remove("winner");
        tileSix.resetValue();

        tileSeven.getTile().getStyleClass().remove("winner");
        tileSeven.resetValue();

        tileEight.getTile().getStyleClass().remove("winner");
        tileEight.resetValue();

        tileNine.getTile().getStyleClass().remove("winner");
        tileNine.resetValue();
    }

    // Don't allow the tile count to go above or below 9
    public void updateTileCount(String operation) {
        switch (operation) {
            case "increase":
                if (numTilesSet < 9) {
                    numTilesSet++;
                }
                break;
            case "decrease":
                if (numTilesSet < 0) {
                    numTilesSet--;
                }
                break;
            case "reset":
                numTilesSet = 0;
                break;
        }
    }
}
