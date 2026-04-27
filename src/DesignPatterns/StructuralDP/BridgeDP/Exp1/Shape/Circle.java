package DesignPatterns.StructuralDP.BridgeDP.Exp1.Shape;

import DesignPatterns.StructuralDP.BridgeDP.Exp1.Color.Color;

public class Circle extends Shape {

    public Circle(Color color){
        super(color);
    }

    @Override
    public void draw() {
        System.out.println("Drawing Circle with color: " + color.fill());
    }


}
