package com.example.demo.nea_start;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Enemy extends Circle {
    public Enemy(Color colour, int x, int y, int size) {

        super(size, colour);

        setCenterX(x);
        setCenterY(y);
    }

}
