package DesignPatterns.StructuralDP.BridgeDP.Exp1.Shape;

import DesignPatterns.StructuralDP.BridgeDP.Exp1.Color.Color;

public class Square extends Shape {

    public Square(Color color){
        super(color);
    }

    @Override
    public void draw() {
        System.out.println("Drawing Square with color: " + color.fill());
    }
}
