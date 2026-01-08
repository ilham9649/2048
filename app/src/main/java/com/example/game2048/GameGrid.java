package com.example.game2048;

import java.util.Random;

public class GameGrid {
    private static final int SIZE = 4;
    private Tile[][] grid;
    private int score;
    private int bestScore;
    private boolean gameWon;
    private boolean gameOver;
    private Random random;

    public GameGrid() {
        grid = new Tile[SIZE][SIZE];
        score = 0;
        bestScore = 0;
        gameWon = false;
        gameOver = false;
        random = new Random();
        initializeGrid();
    }

    private void initializeGrid() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                grid[i][j] = null;
            }
        }
        addRandomTile();
        addRandomTile();
    }

    public void newGame() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                grid[i][j] = null;
            }
        }
        score = 0;
        gameWon = false;
        gameOver = false;
        addRandomTile();
        addRandomTile();
    }

    private void addRandomTile() {
        java.util.List<int[]> emptyCells = new java.util.ArrayList<>();
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (grid[i][j] == null) {
                    emptyCells.add(new int[]{i, j});
                }
            }
        }

        if (!emptyCells.isEmpty()) {
            int[] cell = emptyCells.get(random.nextInt(emptyCells.size()));
            int value = random.nextDouble() < 0.9 ? 2 : 4;
            grid[cell[0]][cell[1]] = new Tile(value);
        }
    }

    private void clearMergedFlags() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (grid[i][j] != null) {
                    grid[i][j].clearMerged();
                }
            }
        }
    }

    public boolean moveLeft() {
        clearMergedFlags();
        boolean moved = false;

        for (int i = 0; i < SIZE; i++) {
            Tile[] row = grid[i].clone();
            grid[i] = new Tile[SIZE];

            int insertPos = 0;
            for (int j = 0; j < SIZE; j++) {
                if (row[j] != null) {
                    if (insertPos > 0 && grid[i][insertPos - 1] != null &&
                        grid[i][insertPos - 1].getValue() == row[j].getValue() &&
                        !grid[i][insertPos - 1].isMerged()) {

                        grid[i][insertPos - 1].setValue(grid[i][insertPos - 1].getValue() * 2);
                        score += grid[i][insertPos - 1].getValue();
                        grid[i][insertPos - 1].setMerged(true);

                        if (grid[i][insertPos - 1].getValue() == 2048) {
                            gameWon = true;
                        }
                        moved = true;
                    } else {
                        grid[i][insertPos] = row[j];
                        if (insertPos != j) {
                            moved = true;
                        }
                        insertPos++;
                    }
                }
            }
        }

        if (moved) {
            if (score > bestScore) {
                bestScore = score;
            }
            addRandomTile();
            checkGameOver();
        }

        return moved;
    }

    public boolean moveRight() {
        clearMergedFlags();
        boolean moved = false;

        for (int i = 0; i < SIZE; i++) {
            Tile[] row = grid[i].clone();
            grid[i] = new Tile[SIZE];

            int insertPos = SIZE - 1;
            for (int j = SIZE - 1; j >= 0; j--) {
                if (row[j] != null) {
                    if (insertPos < SIZE - 1 && grid[i][insertPos + 1] != null &&
                        grid[i][insertPos + 1].getValue() == row[j].getValue() &&
                        !grid[i][insertPos + 1].isMerged()) {

                        grid[i][insertPos + 1].setValue(grid[i][insertPos + 1].getValue() * 2);
                        score += grid[i][insertPos + 1].getValue();
                        grid[i][insertPos + 1].setMerged(true);

                        if (grid[i][insertPos + 1].getValue() == 2048) {
                            gameWon = true;
                        }
                        moved = true;
                    } else {
                        grid[i][insertPos] = row[j];
                        if (insertPos != j) {
                            moved = true;
                        }
                        insertPos--;
                    }
                }
            }
        }

        if (moved) {
            if (score > bestScore) {
                bestScore = score;
            }
            addRandomTile();
            checkGameOver();
        }

        return moved;
    }

    public boolean moveUp() {
        clearMergedFlags();
        boolean moved = false;

        for (int j = 0; j < SIZE; j++) {
            Tile[] column = new Tile[SIZE];
            for (int i = 0; i < SIZE; i++) {
                column[i] = grid[i][j];
            }

            for (int i = 0; i < SIZE; i++) {
                grid[i][j] = null;
            }

            int insertPos = 0;
            for (int i = 0; i < SIZE; i++) {
                if (column[i] != null) {
                    if (insertPos > 0 && grid[insertPos - 1][j] != null &&
                        grid[insertPos - 1][j].getValue() == column[i].getValue() &&
                        !grid[insertPos - 1][j].isMerged()) {

                        grid[insertPos - 1][j].setValue(grid[insertPos - 1][j].getValue() * 2);
                        score += grid[insertPos - 1][j].getValue();
                        grid[insertPos - 1][j].setMerged(true);

                        if (grid[insertPos - 1][j].getValue() == 2048) {
                            gameWon = true;
                        }
                        moved = true;
                    } else {
                        grid[insertPos][j] = column[i];
                        if (insertPos != i) {
                            moved = true;
                        }
                        insertPos++;
                    }
                }
            }
        }

        if (moved) {
            if (score > bestScore) {
                bestScore = score;
            }
            addRandomTile();
            checkGameOver();
        }

        return moved;
    }

    public boolean moveDown() {
        clearMergedFlags();
        boolean moved = false;

        for (int j = 0; j < SIZE; j++) {
            Tile[] column = new Tile[SIZE];
            for (int i = 0; i < SIZE; i++) {
                column[i] = grid[i][j];
            }

            for (int i = 0; i < SIZE; i++) {
                grid[i][j] = null;
            }

            int insertPos = SIZE - 1;
            for (int i = SIZE - 1; i >= 0; i--) {
                if (column[i] != null) {
                    if (insertPos < SIZE - 1 && grid[insertPos + 1][j] != null &&
                        grid[insertPos + 1][j].getValue() == column[i].getValue() &&
                        !grid[insertPos + 1][j].isMerged()) {

                        grid[insertPos + 1][j].setValue(grid[insertPos + 1][j].getValue() * 2);
                        score += grid[insertPos + 1][j].getValue();
                        grid[insertPos + 1][j].setMerged(true);

                        if (grid[insertPos + 1][j].getValue() == 2048) {
                            gameWon = true;
                        }
                        moved = true;
                    } else {
                        grid[insertPos][j] = column[i];
                        if (insertPos != i) {
                            moved = true;
                        }
                        insertPos--;
                    }
                }
            }
        }

        if (moved) {
            if (score > bestScore) {
                bestScore = score;
            }
            addRandomTile();
            checkGameOver();
        }

        return moved;
    }

    private void checkGameOver() {
        // Check if there are empty cells
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (grid[i][j] == null) {
                    return;
                }
            }
        }

        // Check if any adjacent tiles can merge
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                int currentValue = grid[i][j].getValue();

                // Check right neighbor
                if (j < SIZE - 1 && grid[i][j + 1].getValue() == currentValue) {
                    return;
                }

                // Check bottom neighbor
                if (i < SIZE - 1 && grid[i + 1][j].getValue() == currentValue) {
                    return;
                }
            }
        }

        gameOver = true;
    }

    public Tile[][] getGrid() {
        return grid;
    }

    public int getScore() {
        return score;
    }

    public int getBestScore() {
        return bestScore;
    }

    public boolean isGameWon() {
        return gameWon;
    }

    public boolean isGameOver() {
        return gameOver;
    }
}
