package oops;

public class Rectangle extends Shape {

    int length = 10;
    int breadth = 5;

    @Override
    void calculateArea() {
        int area = length * breadth;
        System.out.println("Area of Rectangle: " + area);
    }
}
