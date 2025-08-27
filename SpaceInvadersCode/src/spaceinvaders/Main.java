package spaceinvaders;

import javax.swing.JFrame;

public class Main {
	
	//Gets main game loop from game.java
    public static void main(String[] args) {
        JFrame frame = new JFrame("Space Invaders");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1024, 768);
        frame.setResizable(false);

        Game game = Game.getInstance();
        frame.add(game);
        game.initializeInputHandler(); 
        frame.setVisible(true);
    }
}