package com.example.demo.nea_start;

import javafx.scene.Group;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import java.util.HashMap;
import java.util.Objects;

public class Map {

    public static int[][] MAP;
    public static final int TILE_SIZE = 64;

    boolean openMap;

    // create dictionary to match array integers with color/design of wall
    static HashMap<Integer, Color> wallColours = new HashMap<>();

    // Get Map input
    public Map(int [][] MAP) {
        Map.MAP = MAP;

        // Add values to the dictionary
        wallColours.put(1, Color.WHITE);
        wallColours.put(2, Color.RED);
        wallColours.put(3, Color.BLUE);
        wallColours.put(4, Color.GREEN);
        wallColours.put(5, Color.YELLOW);
        wallColours.put(6, Color.ORANGE);
        wallColours.put(7, Color.PURPLE);

    }

    // loop through map and draw depending on current number
    static void drawMap(Group topDownView) {
        for (int row = 0; row < MAP.length; row++) {
            for (int col = 0; col < MAP[row].length; col++) {

            // add grid lines between tiles
                // final int GAP = 1;

                // create tile
                Rectangle wall = new Rectangle(
                        col * TILE_SIZE,
                        row * TILE_SIZE,
                        TILE_SIZE,
                        TILE_SIZE
                        //TILE_SIZE - GAP,
                        //TILE_SIZE - GAP
                );

                switch (MAP[row][col]){

                    // create walls with corresponding colours
                    case 1 -> wall.setFill(wallColours.get(1));
                    case 2 -> wall.setFill(wallColours.get(2));
                    case 3 -> wall.setFill(wallColours.get(3));
                    case 4 -> wall.setFill(wallColours.get(4));
                    case 5 -> wall.setFill(wallColours.get(5));
                    case 6 -> wall.setFill(wallColours.get(6));
                    case 7 -> wall.setFill(wallColours.get(7));

                    // create empty space
                    case 0 -> wall.setFill(Color.BLACK);
                }

                topDownView.getChildren().add(wall);
            }
        }
    }
    // Display map if TAB key pressed
    public void keyPressed(KeyCode key) {
        if (Objects.requireNonNull(key) == KeyCode.TAB) {
            openMap = true;
        }
    }

    // Stop displaying map if TAB key released
    public void keyReleased(KeyCode key) {
        if (Objects.requireNonNull(key) == KeyCode.TAB) {
            openMap = false;
        }
    }
}
