package spaceinvaders;

//handles spawning rows for aliens
import java.util.ArrayList;
import java.util.List;

public class AlienSpawner {
	
	//creates grid for enemies to spawn in
	
    public List<GameObject> spawnAliens(int startX, int startY, int rows, int columns) {
        List<GameObject> aliens = new ArrayList<>();
        int spacingX = 100;
        int spacingY = 60;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < columns; col++) {
                String type = getEnemyTypeForRow(row); //determines enemy type from switch statement
                aliens.add(GameFactory.createEnemy(startX + col * spacingX, startY + row * spacingY, type));
            }
        }
        return aliens;
    }

    //determines enemy type for each row in switch statement
    private String getEnemyTypeForRow(int row) {
        switch (row) {
            case 0:
                return "top"; 
            case 1:
                return "middle"; 
            case 2:
                return "bottom"; 
            default:
            	//invalid row
                throw new IllegalArgumentException("Invalid row index: " + row);
        }
    }
}
 