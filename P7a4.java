class ParentDemo {
    String role = "Parent Class";

    ParentDemo(String msg) {
        System.out.println("Parent constructor: " + msg);
    }

    void show() {
        System.out.println("Show method from " + role);
    }
}

class ChildDemo extends ParentDemo {
    String role = "Child Class";

    ChildDemo() {
        super("Initialized via super()");
    }

    @Override
    void show() {
        super.show();
        System.out.println("Parent role via super.role: " + super.role);
        System.out.println("Child role via this.role: " + this.role);
    }
}

public class P7a4 {
    public static void main(String[] args) {
        ChildDemo obj = new ChildDemo();
        obj.show();
    }
}
