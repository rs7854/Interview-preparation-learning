package DesignPatterns.StructuralDP.BridgeDP.Exp1;

import DesignPatterns.StructuralDP.BridgeDP.Exp1.Color.BlueColor;
import DesignPatterns.StructuralDP.BridgeDP.Exp1.Color.RedColor;
import DesignPatterns.StructuralDP.BridgeDP.Exp1.Shape.Circle;
import DesignPatterns.StructuralDP.BridgeDP.Exp1.Shape.Shape;
import DesignPatterns.StructuralDP.BridgeDP.Exp1.Shape.Square;

public class BridgeDemo {


    public static void main(String[] args) {

        Shape redCircle = new Circle(new RedColor());
        redCircle.draw();

        Shape blueSquare = new Square(new BlueColor());
        blueSquare.draw();

    }
}
