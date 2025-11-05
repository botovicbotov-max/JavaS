package Examle;

public class Exam {

//        private String name;
//        private double pass;
//
//        public void set(String name, double pass) {
//            this.name = name;
//            this.pass = pass;
//        }
//
//        public String getName() {
//            return name;
//        }
//
//        public double getPass() {
//            return pass;
//        }
//
//        public String toString() {
//            return "Имя: " + this.name
//                    + ", " +
//                    "Пароль: " + this.pass;
//        }

        static public final double PI = 3.14;

        public double s;
        public double r;

        public void set(double area) {
            this.s = area;
        }

        public double Radius() {
            return Math.sqrt(s / PI);
        }
}
