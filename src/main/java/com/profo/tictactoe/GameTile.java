package com.profo.tictactoe;

import javafx.scene.control.Button;

public class GameTile {
    private char tileValue;
    private boolean isSet = false;
    private Button tile;
    private final int btnPrefSize = 150;

    GameTile(Button tile) {
        this.tile = tile;
        this.tile.setPrefSize(btnPrefSize,btnPrefSize);
    }

    public void resetValue() {
        isSet = false;
        // set value to null character
        tileValue = '\u0000';
        tile.setText("");
        App.getGameBoard().updateTileCount("decrease");
    }

    public void setValue(char value) {
        // Ensure each tile is set only once
        if (!isSet) {
            this.tileValue = value;
            this.isSet = true;
            tile.setText(value + "");
            App.getGameBoard().updateTileCount("increase");
        }
    }

    public char getValue() { return tileValue; }

    public Button getTile() { return tile; }
}
