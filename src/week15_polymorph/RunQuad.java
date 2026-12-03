package week15_polymorph;

import java.util.Scanner;

class Quadrilateral {

    public void showDescription() {
        System.out.println("- is quadrilateral");
    }

}

class Rectangle extends Quadrilateral {

    public Rectangle() {
        super();
    }

    @Override
    public void showDescription() {
        super.showDescription();
        System.out.println("- has 4 right angles");
    }
}

class Square extends Rectangle {

    public Square() {
        super();
    }

    @Override
    public void showDescription() {
        super.showDescription();
        System.out.println("- has 4 equal sides");
    }
}

class Parallelogram extends Quadrilateral {

    public Parallelogram() {
        super();
    }

    public void showDescription() {
        super.showDescription();
        System.out.println("- has 2 pairs of parallel sides");
    }
}

class Rhombus extends Parallelogram {

    public Rhombus() {
        super();
    }

    public void showDescription() {
        super.showDescription();
        System.out.println("- has 4 congruent sides");
    }
}

class Trapezoid extends Quadrilateral {

    public Trapezoid() {
        super();
    }

    public void showDescription() {
        super.showDescription();
        System.out.println("- has 1 pair of parallel sides");
    }
}

public class RunQuad {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Quadrilateral r = new Rectangle();
        Quadrilateral s = new Square();
        Quadrilateral p = new Parallelogram();
        Quadrilateral h = new Rhombus();
        Quadrilateral t = new Trapezoid();

        System.out.print("""
                         Select from the following:
                         R - Rectangle
                         S - Square
                         P - Parallelogram
                         H - Rhombus
                         T - Trapezoid
                         """);
        System.out.print(": ");
        String input = sc.nextLine().toUpperCase();

        switch (input) {
            case "R" -> {
                System.out.println("A Rectangle: ");
                r.showDescription();
            }
            case "S" -> {
                System.out.println("A square: ");
                s.showDescription();
            }
            case "P" -> {
                System.out.println("A parallelogram: ");
                p.showDescription();
            }
            case "H" -> {
                System.out.println("A rhombus: ");
                h.showDescription();
            }
            case "T" -> {
                System.out.println("A trapezoid: ");
                t.showDescription();
            }
            default ->
                System.out.println("Please insert a correct option.");
        }

    }
}
