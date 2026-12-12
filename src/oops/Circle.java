package oops;

public class Circle extends Shape {

    double radius = 7;

    @Override
    void calculateArea() {
        double area = 3.14 * radius * radius;
        System.out.println("Area of Circle: " + area);
    }
}

