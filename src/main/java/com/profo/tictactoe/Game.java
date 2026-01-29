package com.profo.tictactoe;

public class Game {
    private char currentPlayer;
    private char winner;
    public boolean isStarted = false;

    Game(char currentPlayer) {
        this.currentPlayer = currentPlayer;
    }

    public void start() {
        currentPlayer = 'X';
        App.lblPlayer.setText("Current Player: " + currentPlayer);
        App.gameStartBtn.setVisible(false);
        App.getGameBoard().clearBoard();
        isStarted = true;
    }

    public void endGame(String endCondition) {
        switch (endCondition) {
            case "winner":
                App.lblPlayer.setText("Winner! Player " + winner);
                break;

            case "draw":
                App.lblPlayer.setText("It's a Draw, Try Again");
                break;
        }

        isStarted = false;
        App.gameStartBtn.setVisible(true);
    }

    public boolean checkDraw() {
        return App.getGameBoard().numTilesSet == 9;
    }

    public boolean checkWinner() {
        GameBoard board = App.getGameBoard();
        char tile1 = board.tileOne.getValue();
        char tile2 = board.tileTwo.getValue();
        char tile3 = board.tileThree.getValue();
        char tile4 = board.tileFour.getValue();
        char tile5 = board.tileFive.getValue();
        char tile6 = board.tileSix.getValue();
        char tile7 = board.tileSeven.getValue();
        char tile8 = board.tileEight.getValue();
        char tile9 = board.tileNine.getValue();

        // Check horizontal win conditions
        // Make sure they're not all null first
        if (tile1 != '\u0000') {
            if (tile1 == tile2 && tile1 == tile3) {
                winner = tile1;
                board.tileOne.getTile().getStyleClass().add("winner");
                board.tileTwo.getTile().getStyleClass().add("winner");
                board.tileThree.getTile().getStyleClass().add("winner");
                return true ;
            }
        }

        if (tile4 != '\u0000') {
            if (tile4 == tile5 && tile4 == tile6) {
                winner = tile4;
                board.tileFour.getTile().getStyleClass().add("winner");
                board.tileFive.getTile().getStyleClass().add("winner");
                board.tileSix.getTile().getStyleClass().add("winner");
                return true ;
            }
        }

        if (tile7 != '\u0000') {
            if (tile7 == tile8 && tile7 == tile9) {
                winner = tile7;
                board.tileSeven.getTile().getStyleClass().add("winner");
                board.tileEight.getTile().getStyleClass().add("winner");
                board.tileNine.getTile().getStyleClass().add("winner");
                return true ;
            }
        }

        // Check vertical win conditions
        // Make sure they're not all null first
        if (tile1 != '\u0000') {
            if (tile1 == tile4 && tile1 == tile7) {
                winner = tile1;
                board.tileOne.getTile().getStyleClass().add("winner");
                board.tileFour.getTile().getStyleClass().add("winner");
                board.tileSeven.getTile().getStyleClass().add("winner");
                return true ;
            }
        }

        if (tile2 != '\u0000') {
            if (tile2 == tile5 && tile2 == tile8) {
                winner = tile2;
                board.tileTwo.getTile().getStyleClass().add("winner");
                board.tileFive.getTile().getStyleClass().add("winner");
                board.tileEight.getTile().getStyleClass().add("winner");
                return true ;
            }
        }

        if (tile3 != '\u0000') {
            if (tile3 == tile6 && tile3 == tile9) {
                winner = tile3;
                board.tileThree.getTile().getStyleClass().add("winner");
                board.tileSix.getTile().getStyleClass().add("winner");
                board.tileNine.getTile().getStyleClass().add("winner");
                return true ;
            }
        }

        // Check diagonal win conditions
        // Make sure they're not all null first
        if (tile1 != '\u0000') {
            if (tile1 == tile5 && tile1 == tile9) {
                winner = tile1;
                board.tileOne.getTile().getStyleClass().add("winner");
                board.tileFive.getTile().getStyleClass().add("winner");
                board.tileNine.getTile().getStyleClass().add("winner");
                return true ;
            }
        }

        if (tile3 != '\u0000') {
            if (tile3 == tile5 && tile3 == tile7) {
                winner = tile3;
                board.tileThree.getTile().getStyleClass().add("winner");
                board.tileFive.getTile().getStyleClass().add("winner");
                board.tileSeven.getTile().getStyleClass().add("winner");
                return true ;
            }
        }
        return false;
    }


    public char getCurrentPlayer() { return currentPlayer; }

    public void switchPlayer() {
        if (checkWinner()) {
            endGame("winner");
        } else if (checkDraw()) {
            endGame("draw");
        } else {
            switch (currentPlayer) {
                case 'X':
                    currentPlayer = 'O';
                    break;
                case 'O':
                    currentPlayer = 'X';
                    break;
            }
            App.lblPlayer.setText("Current Player: " + currentPlayer);
        };
    }
}
