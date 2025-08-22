package Homework;
    class Triangle extends Shape {
            private double side;

        public Triangle(double side) {
            this.side = side;
        }

        @Override
              public double getPerimeter() {
              return 3 * side;
    }
}
