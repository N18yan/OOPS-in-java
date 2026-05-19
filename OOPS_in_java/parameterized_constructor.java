
// A constructor throw which we can pass one or more parameter is called parameterized constructor


class A {
    int x;
    int y;  // instance variables

    // parameterized constructor
    A(int a, int b) {
        x = a;
        y = b;
    }

    // parameterized constructor (overloaded)
    A(int a, String b) {
        System.out.println(a + " " + b);
    }

    void show() {
        System.out.println(x + " " + y);
    }
}

public class parameterized_constructor {
    public static void main(String[] args) {

        A r = new A(10, 20);
        r.show();

        A ref = new A(20, "nayan");
    }
}


