package Homework;
    class Cirele extends Shape {
        private  double  radius;

        public Cirele(double radius) {
            this.radius = radius;
        }

        @Override
            public double getPerimeter () {
                return 2 * Math.PI * radius;
            }
        }
