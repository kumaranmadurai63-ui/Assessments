package corejavatest;

public class Polymorphism {

    void calculateArea() {
        System.out.println("Area of Shape");
    }
}

class Rectangle extends Polymorphism {

    int length = 10;
    int breadth = 5;

    @Override
    void calculateArea() {

        int area = length * breadth;

        System.out.println("Rectangle Area: " + area);
    }
}

class Circle extends Polymorphism {

    double radius = 7;

    @Override
    void calculateArea() {

        double area = 3.14 * radius * radius;

        System.out.println("Circle Area: " + area);
    }



    public static void main(String[] args) {
    	// TODO Auto-generated method stub

        Polymorphism  polymorphism;

        polymorphism = new Rectangle();
        polymorphism.calculateArea();

        polymorphism = new Circle();
        polymorphism.calculateArea();
    }
}