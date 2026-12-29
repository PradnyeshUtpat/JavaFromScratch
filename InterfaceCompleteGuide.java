/*
 * File: InterfaceCompleteGuide.java
 *
 * Covers 6 core interface & inheritance concepts:
 *   1. Abstract methods in interfaces
 *   2. Default methods and overriding
 *   3. Static methods in interfaces
 *   4. Conflicting default methods (and the "class wins" rule)
 *   5. Abstract classes implementing interfaces
 *   6. Passing abstract method responsibility down an inheritance chain
 */

// =========================================================================
// 1. ABSTRACT METHODS, 2. DEFAULT METHODS, & 3. STATIC METHODS IN INTERFACES
// =========================================================================
interface Notification {
    // Constants in an interface are implicitly: public static final
    int MAX_RETRIES = 3;

    // 1. Abstract method:
    //    Implicitly `public abstract` even if you don't write those keywords.
    void send(String message);

    // 2. Default method (Java 8+):
    //    Has a body. Implementing classes inherit it automatically,
    //    and MAY override it if they need custom behavior.
    default void log(String message) {
        System.out.println("[DEFAULT LOG] " + message);
    }

    // 3. Static method (Java 8+):
    //    Belongs strictly to the interface itself.
    //    NOT inherited by implementing classes — must be called as Notification.info().
    static void info() {
        System.out.println("[STATIC] Max retries allowed: " + MAX_RETRIES);
    }
}

// Uses the inherited default log() as-is
class EmailNotification implements Notification {
    // Must be `public` — interface methods are implicitly public,
    // so narrowing visibility (e.g. package-private) is a compile error.
    @Override
    public void send(String message) {
        System.out.println("Email sent: " + message);
    }
}

// Overrides the default log() method with custom behavior
class SmsNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("SMS sent: " + message);
    }

    @Override
    public void log(String message) {
        // Optional: reuse the interface's default implementation via InterfaceName.super
        Notification.super.log("(from SMS override) " + message);
        System.out.println("[SMS LOG] Saved SMS audit entry.");
    }
}

// =========================================================================
// 4. CONFLICTING DEFAULT METHODS (MULTIPLE INHERITANCE CONFLICT)
// =========================================================================
interface LeftChannel {
    default void connect() {
        System.out.println("LeftChannel connected.");
    }
}

interface RightChannel {
    default void connect() {
        System.out.println("RightChannel connected.");
    }
}

// Both interfaces provide default connect() with the exact same signature.
// Java REFUSES to guess which one to inherit -> compile error unless we override it!
class StereoSystem implements LeftChannel, RightChannel {
    @Override
    public void connect() {
        // Pick one, pick both, or write completely new logic:
        LeftChannel.super.connect();
        RightChannel.super.connect();
        System.out.println("StereoSystem ready (both channels active).");
    }
}

// Bonus rule: "Class wins over interface"
// If a superclass already defines a matching concrete method, no conflict occurs
// and the superclass version is inherited automatically.
class BaseDevice {
    public void connect() {
        System.out.println("BaseDevice.connect() wins over interface default.");
    }
}

class HybridDevice extends BaseDevice implements LeftChannel {
    // No override required! BaseDevice.connect() takes precedence over LeftChannel.connect().
}

// =========================================================================
// 5. ABSTRACT CLASSES IMPLEMENTING INTERFACES
// 6. PASSING IMPLEMENTATION RESPONSIBILITY DOWN AN INHERITANCE CHAIN
// =========================================================================
interface PaymentPipeline {
    void validate();    // step 1
    void charge();      // step 2
    void sendReceipt(); // step 3

    default void run() {
        validate();
        charge();
        sendReceipt();
    }
}

// Level 1: Abstract class implements ONLY 1 of 3 methods.
// Remaining responsibility (charge, sendReceipt) is passed down to subclasses.
abstract class BasePayment implements PaymentPipeline {
    @Override
    public void validate() {
        System.out.println("Step 1 [BasePayment]: Validated payment details.");
    }

    // Can even introduce a brand-new abstract method of its own:
    abstract void audit();
}

// Level 2: Still abstract — implements charge() and audit(),
// but still leaves sendReceipt() unimplemented for the next subclass.
abstract class OnlinePayment extends BasePayment {
    @Override
    public void charge() {
        System.out.println("Step 2 [OnlinePayment]: Charged card via gateway.");
    }

    @Override
    void audit() {
        System.out.println("[OnlinePayment]: Logged gateway transaction.");
    }
}

// Level 3: Concrete class — MUST implement every remaining abstract method
// (here, sendReceipt()) so objects of this class can be created.
class ReceiptedOnlinePayment extends OnlinePayment {
    @Override
    public void sendReceipt() {
        System.out.println("Step 3 [ReceiptedOnlinePayment]: Emailed receipt to buyer.");
    }
}

// =========================================================================
// MAIN — RUN ALL DEMOS
// =========================================================================
public class InterfaceCompleteGuide {
    public static void main(String[] args) {
        System.out.println("=== 1, 2, 3: Abstract, Default, and Static Methods ===");
        Notification.info(); // Valid: called on the interface name
        // EmailNotification.info(); // COMPILE ERROR: static interface methods are not inherited
        // email.info();             // COMPILE ERROR: cannot call on an instance

        Notification email = new EmailNotification();
        email.send("Welcome!");
        email.log("Welcome!");

        System.out.println();
        Notification sms = new SmsNotification();
        sms.send("OTP: 1234");
        sms.log("OTP: 1234");

        System.out.println("\n=== 4: Conflicting Default Methods ===");
        StereoSystem stereo = new StereoSystem();
        stereo.connect();

        System.out.println("\n--- Class Wins Over Interface Default ---");
        HybridDevice hybrid = new HybridDevice();
        hybrid.connect();

        System.out.println("\n=== 5 & 6: Abstract Class & Inheritance Chain ===");
        // new BasePayment();    // COMPILE ERROR: abstract
        // new OnlinePayment();  // COMPILE ERROR: abstract
        PaymentPipeline payment = new ReceiptedOnlinePayment();
        payment.run(); // validate (BasePayment) -> charge (OnlinePayment) -> sendReceipt (ReceiptedOnlinePayment)

        // Calling the abstract method introduced in BasePayment requires a BasePayment (or subclass) reference:
        ((BasePayment) payment).audit();
    }
}

/*
 * QUICK REVISION SUMMARY
 * ----------------------
 * 1. Interface abstract methods are implicitly `public abstract`.
 *    Implementing methods must be `public`.
 * 2. Interface `default` methods provide a body so classes can inherit or override them.
 *    Inside an overriding class, call the default version with `InterfaceName.super.method()`.
 * 3. Interface `static` methods belong ONLY to the interface (`InterfaceName.method()`).
 *    They are NOT inherited by implementing classes or subinterfaces.
 * 4. If two interfaces define the same `default` method signature, the implementing class
 *    MUST override it to resolve the conflict (using `A.super.m()`, `B.super.m()`, or new code).
 *    If a superclass already provides a concrete method with that signature, the class wins.
 * 5. An `abstract` class implementing an interface does NOT have to implement all its methods.
 * 6. Any unimplemented abstract method is passed down the inheritance chain until the first
 *    concrete (non-abstract) subclass implements everything remaining.
 */
