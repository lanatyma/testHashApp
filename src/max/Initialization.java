package max;

public class Initialization {

    static int i;
    static String s;

    public static void main(String[] args) {
        Parent object = new Child();

        object.run(object);
    }


}


class Parent {
    String name = "Parent";

    void run(Parent parent) {
        System.out.println(name + "This is parent's method");
    }
}

class Child extends Parent {
    String name ="Child";

    @Override
    void run(Parent parent) {
        System.out.println(name + "This is child's method");
    }


}