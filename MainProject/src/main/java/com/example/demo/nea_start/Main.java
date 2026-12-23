package com.example.demo.nea_start;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class Main extends Application {

    // assign the size of the walls
    public static final int screenWidth = (int) Screen.getPrimary().getBounds().getWidth();
    public static final int screenHeight =  (int) Screen.getPrimary().getBounds().getHeight();

    // create a map, 1 represents a wall, 0 represents empty space to walk in
    public static final int[][] MAP = {
            {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1},
            {1,0,2,2,0,0,0,5,0,0,0,0,6,6,0,0,0,3,0,0,0,0,7,7,0,0,0,4,0,0,0,1},
            {1,0,2,0,0,5,5,5,0,0,4,0,6,0,0,0,3,3,0,0,0,7,0,7,0,0,4,4,4,0,0,1},
            {1,0,0,0,0,5,0,0,0,4,4,4,0,0,0,3,0,3,0,0,0,0,0,0,0,4,0,0,4,0,0,1},
            {1,7,7,0,0,0,0,0,4,0,0,4,0,0,0,0,0,0,2,2,0,5,5,0,0,0,0,0,0,0,0,1},
            {1,7,0,7,0,0,6,0,4,4,0,0,0,0,0,0,2,2,2,0,0,5,0,5,0,0,3,3,0,0,0,1},
            {1,0,7,7,0,6,6,6,0,0,0,0,5,0,0,2,0,0,2,0,0,0,0,5,5,0,3,0,0,0,0,1},
            {1,0,0,0,0,0,6,0,0,0,5,5,5,0,0,0,0,0,0,0,4,0,0,0,0,0,3,3,0,0,0,1},
            {1,3,0,0,2,0,0,0,0,5,0,5,0,0,7,7,0,0,4,4,4,0,0,0,6,6,0,0,0,0,0,1},
            {1,3,3,0,2,2,0,0,0,0,0,0,0,7,7,0,0,4,0,4,0,0,6,0,6,0,0,5,0,0,0,1},
            {1,0,0,0,0,2,0,0,6,6,0,0,7,0,0,0,0,0,0,0,0,6,6,6,0,0,5,5,5,0,0,1},
            {1,0,0,5,0,0,0,6,0,6,0,0,0,0,3,3,0,0,0,0,0,0,0,0,0,5,0,0,5,0,0,1},
            {1,0,5,5,5,0,0,6,6,6,0,0,0,3,0,3,0,2,0,0,7,0,0,0,0,0,0,0,0,0,0,1},
            {1,0,0,5,0,0,0,0,0,0,0,0,3,3,3,0,0,2,2,0,7,7,0,4,4,0,0,0,6,0,0,1},
            {1,0,0,0,0,4,4,0,0,0,0,3,0,0,0,0,0,0,2,0,0,7,0,4,0,4,0,6,6,6,0,1},
            {1,2,0,0,4,0,4,4,0,0,0,0,0,0,5,5,0,0,0,0,0,0,0,0,0,4,4,0,0,6,0,1},
            {1,2,2,0,0,4,0,0,0,7,0,0,0,5,0,5,0,0,3,0,0,0,2,2,0,0,0,0,0,0,0,1},
            {1,0,2,0,0,0,0,7,7,7,0,0,0,5,5,5,0,3,3,3,0,2,0,2,0,0,0,4,0,0,0,1},
            {1,0,0,0,0,0,7,0,7,0,0,0,0,0,0,0,0,0,3,0,0,0,0,0,0,4,4,4,0,0,0,1},
            {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1}
    }  ;

    @Override
    public void start(Stage stage) {

        Group topDownViewMap = new Group();
        Group firstPersonView = new Group();

        // Stack the map and game scenes on top of each other
        StackPane root = new StackPane();
        root.getChildren().add(firstPersonView);
        root.getChildren().add(topDownViewMap);

        // add the scenes to stage
        Scene scene = new Scene(root,screenWidth, screenHeight);

        // draw the map
        Map map = new Map(MAP);
        map.drawMap(topDownViewMap);

        // Add a player
        Player player = new Player(Color.YELLOW, 92, 92, 8);
        Enemy enemy = new Enemy(Color.RED, 100, 100, 20);
        topDownViewMap.getChildren().add(player);
        topDownViewMap.getChildren().add(enemy);
        for (int i = 0; i < player.ray.size(); i++) {
            topDownViewMap.getChildren().add(player.ray.get(i).getRay());
        }

        //Create First Person view
        Renderer renderer = new Renderer(screenWidth, screenHeight);
        firstPersonView.getChildren().add(renderer);

        // Add the checks to see if the player has pressed a key
        scene.setOnKeyPressed(e -> {
            player.keyPressed(e.getCode());
            map.keyPressed(e.getCode());
        });
        scene.setOnKeyReleased(e -> {
            player.keyReleased(e.getCode());
            map.keyReleased(e.getCode());
        });


        // create game loop for player movement
        new AnimationTimer() {
            @Override
            public void handle(long now) {
                player.movement(MAP);
                renderer.render(player);

                // Display map if TAB key is pressed
                topDownViewMap.setOpacity(0);
                if (map.openMap){
                    topDownViewMap.setOpacity(0.7);
                }
            }
        }.start();

        scene.setFill(Color.GRAY);

        // Build the scene
        stage.setScene(scene);
        stage.setTitle("Demo");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}