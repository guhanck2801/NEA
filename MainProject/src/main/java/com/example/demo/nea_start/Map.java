package com.example.demo.nea_start;

import javafx.scene.Group;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import java.util.HashMap;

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

                if (MAP[row][col] == 1) {
                    // White wall
                    wall.setFill(wallColours.get(1));
                } else if(MAP[row][col] == 2){
                    // Red wall
                    wall.setFill(wallColours.get(2));
                } else if(MAP[row][col] == 3){
                    // Blue wall
                    wall.setFill(wallColours.get(3));
                }else {
                    // Empty space
                    wall.setFill((Color.BLACK));
                }
                topDownView.getChildren().add(wall);
            }
        }
    }
    // Display map if TAB key pressed
    public void keyPressed(KeyCode key) {
        switch (key) {
            case TAB -> openMap = true;
        }
    }

    // Stop displaying map if TAB key released
    public void keyReleased(KeyCode key) {
        switch (key) {
            case TAB -> openMap = false;
        }
    }
}
