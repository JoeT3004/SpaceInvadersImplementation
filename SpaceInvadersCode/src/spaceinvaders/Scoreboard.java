package spaceinvaders;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

public class Scoreboard {
    private int score = 0;

    //match correct score value
    public void increaseScore(int value) {
        score += value;
    }
    
    //render score on screen
    public void render(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.ITALIC, 20));
        g.drawString("Score: " + score, 20, 30);
    }

    public int getScore() {
        return score;
    }
}
