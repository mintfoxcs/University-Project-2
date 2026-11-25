package org.uob.a2.gameobjects;

public class Score {
    
    private int score = 100;

    //Get + Update methods
    public int getScore() {
        return score;
    }

    public void move() {
        score -= 1;
    }

    public void unlock() {
        score += 10;
    }
}