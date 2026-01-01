class Parent {
    protected void protect() {
        System.out.println("I'm inside protected method");
    }
}

class Child extends Parent {
    public void callPrivate() {
        privateMethod(); // private method called inside same class
    }

    private void privateMethod() {
        System.out.println("I'm inside private method");
    }
}

public class Access {
    public static void main(String[] args) {
        Child kid = new Child();
        kid.protect();        // allowed (same package)
        kid.callPrivate();    // indirect call to private method
    }
}
