package com.example.game2048;

public class Tile {
    private int value;
    private boolean merged;

    public Tile(int value) {
        this.value = value;
        this.merged = false;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public boolean isMerged() {
        return merged;
    }

    public void setMerged(boolean merged) {
        this.merged = merged;
    }

    public void clearMerged() {
        merged = false;
    }
}
