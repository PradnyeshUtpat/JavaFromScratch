/*
 * File: ThisSuperDynamicDispatchDemo.java
 *
 * CONCEPT: this.show() vs super.show() when inheritance and overriding
 *          are combined.
 *
 * KEY RULES
 * ----------
 * 1. `this` refers to the CURRENT OBJECT, not "the class where this
 *    method was written".
 *
 * 2. `this.show()` is a normal instance-method call. If the current
 *    object is a GrandChild, Java performs runtime method dispatch and
 *    executes GrandChild.show() when it overrides show().
 *
 * 3. `super.show()` explicitly calls the superclass implementation
 *    relative to the class containing that line of code.
 *
 * 4. A reference cast changes the compile-time view of an object.
 *    It does NOT create a new object or change the object's runtime type.
 */

public class ThisSuperDynamicDispatchDemo {

    static class Parent {
        void show() {
            System.out.println("Parent.show()");
        }
    }

    static class Child extends Parent {
        @Override
        void show() {
            System.out.println("Child.show()");
        }

        void display() {
            System.out.println("Inside Child.display():");

            // `this` is the actual object on which display() was invoked.
            // If that object is a GrandChild, this.show() dispatches to
            // GrandChild.show(), not Child.show().
            System.out.print("this.show()  -> ");
            this.show();

            // `super` is resolved from the class where this code lives:
            // Child's immediate superclass is Parent.
            // So this explicitly calls Parent.show().
            System.out.print("super.show() -> ");
            super.show();
        }
    }

    static class GrandChild extends Child {
        @Override
        void show() {
            System.out.println("GrandChild.show()");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Calling display() on a Child object ===");
        Child child = new Child();
        child.display();

        System.out.println("\n=== Calling inherited display() on a GrandChild object ===");
        GrandChild grandChild = new GrandChild();
        grandChild.display();

        System.out.println("\n=== Upcast to Parent, then downcast to Child (runtime type is still GrandChild) ===");
        Parent parentRef = grandChild;
        System.out.print("parentRef.show() -> ");
        parentRef.show(); // GrandChild.show()

        Child childRef = (Child) parentRef;
        childRef.display(); // this.show() -> GrandChild.show(), super.show() -> Parent.show()
    }
}
