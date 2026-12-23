package com.example.demo.nea_start;

import javafx.scene.paint.Color;
import javafx.scene.shape.Line;

public class Raycaster extends Line {
    private double distance;
    private boolean verticalWall = false;
    private double angle;
    private final int[] wallTile = new int[2];

    public Raycaster(Color colour, double startX, double startY, double angle){
        super();

        setStroke(colour);

        setOpacity(0.15);

        updateRay(startX, startY, angle, Main.MAP);
    }

    public Raycaster getRay(){return this;}

    public void updateRay(double x, double y, double angle, int[][] map){
        this.angle = angle;

        setStartX(x);
        setStartY(y);

        DDA(x, y, angle, map);

    }

    public void DDA(double x, double y, double angle, int [][]map){

        // Figure out direction ray will travel
        double rayDirX = Math.sin(Math.toRadians(angle));
        double rayDirY = -Math.cos(Math.toRadians(angle));

        //Find whcih maptile the player is currently on
        int mapX = (int) (x / Map.TILE_SIZE) ;
        int mapY = (int) (y / Map.TILE_SIZE);

        // Figure out distnace ray has to travel to cross a whole grid square along both axis
        double changeDistX = Math.abs(1 / rayDirX);
        double changeDistY = Math.abs(1 / rayDirY);

        int stepX;
        int stepY;

        //Distance from polayer to first vertical/horizontal girdlines
        double sideDistX;
        double sideDistY;

        //Find out direction of travel along both axis
        if (rayDirX < 0){
            stepX = -1;
            sideDistX = (x / Map.TILE_SIZE - mapX) * changeDistX;
        } else {
            stepX = 1;
            sideDistX = (mapX + 1 - x / Map.TILE_SIZE) * changeDistX;
        }

        if (rayDirY < 0){
            stepY = -1;
            sideDistY = (y / Map.TILE_SIZE - mapY) * changeDistY;
        } else {
            stepY = 1;
            sideDistY = (mapY + 1 - y / Map.TILE_SIZE) * changeDistY;
        }

        //check if ray has hit wall
        boolean hitWall = false;

        // loop to move through map until a wall is hit
        while (!hitWall) {
            // check if vertical grid boundary is closest, else
            if (sideDistX < sideDistY){

                sideDistX += changeDistX;
                mapX += stepX;

                verticalWall = true;

            } else {

                sideDistY += changeDistY;
                mapY += stepY;

                verticalWall = false;
            }

            //Check whether the tile is a wall
            if (mapY < 0 || mapY >= map.length || mapX < 0 || mapX >= map[0].length) {
                hitWall = true;
                wallTile[0] = mapX;
                wallTile[1] = mapY;
            } else if (map[mapY][mapX] != 0) {
                hitWall = true;
                wallTile[0] = mapX;
                wallTile[1] = mapY;
            }
        }
        drawLine line = new drawLine(changeDistX, changeDistY, sideDistX, sideDistY);

        // Find the distance from sprite to the wall
        if (verticalWall) {
            distance = line.sideDistX() - line.changeDistX();
        } else {
            distance = line.sideDistY() - line.changeDistY();
        }

        distance *= Map.TILE_SIZE;

        double endX = x + rayDirX * (distance - 1);
        double endY = y + rayDirY * (distance - 1);

        setEndX(endX);
        setEndY(endY);
    }

    private record drawLine(double changeDistX, double changeDistY, double sideDistX, double sideDistY) {
    }

    public double getAngle() {
        return angle;
    }

    public double getDistance() {
        return distance;
    }

    public int[] getWallTile(){return wallTile;}

    public boolean isVerticalWall() {
        return verticalWall;
    }
}
