package DesignPatterns.StructuralDP.BridgeDP.Exp1.Shape;

import DesignPatterns.StructuralDP.BridgeDP.Exp1.Color.Color;

public abstract class Shape {

    protected Color color;

    public Shape(Color color){
        this.color = color;
    }

    public abstract void draw();
}
