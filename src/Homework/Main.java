package Homework;
public class Main {
    public static void main(String[] args) {

     Square square = new Square(4);
     System.out.println("Square perimeter: " + square.getPerimeter());
     Rectangle  rectangle = new Rectangle(6,8);
     System.out.println("Rectangle perimeter: " + rectangle.getPerimeter());
     Pentagon  pentagon = new Pentagon(3);
     System.out.println("Pentagon perimeter: " + rectangle.getPerimeter());
     Cirele  cirele  = new Cirele(2);
     System.out.println("Circle perimeter: " + cirele.getPerimeter());
     Triangle triangle = new Triangle(8);
     System.out.println("Triangle perimeter: " + triangle.getPerimeter());



}}
