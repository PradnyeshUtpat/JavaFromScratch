public class StringBuffer_ {
    public static void main(String[] args) {
        // Create a StringBuffer
        StringBuffer stringBuffer = new StringBuffer("Hello");
        System.out.println(stringBuffer + " " + System.identityHashCode(stringBuffer));
        String str = stringBuffer.toString();
        System.out.println(str + " " + System.identityHashCode(str));
        String str2 = "Hello";
        System.out.println(str2 + " " + System.identityHashCode(str2));
        String str3 = new String("Hello");
        System.out.println(str3 + " " + System.identityHashCode(str3));

        // equals() vs == with StringBuffer and memory allocation
        StringBuffer stringBuffer2 = new StringBuffer("Hello");
        StringBuffer stringBufferRef = stringBuffer; // points to the SAME heap object
        System.out.println("stringBuffer2: " + stringBuffer2 + " " + System.identityHashCode(stringBuffer2));
        System.out.println("stringBufferRef: " + stringBufferRef + " " + System.identityHashCode(stringBufferRef));

        System.out.println("\n--- == vs equals() ---");
        System.out.println("stringBuffer == stringBuffer2: " + (stringBuffer == stringBuffer2));           // false (different heap objects)
        System.out.println("stringBuffer.equals(stringBuffer2): " + stringBuffer.equals(stringBuffer2));   // false (Object.equals compares references)
        System.out.println("stringBuffer == stringBufferRef: " + (stringBuffer == stringBufferRef));       // true (same heap reference)
        System.out.println("stringBuffer.equals(stringBufferRef): " + stringBuffer.equals(stringBufferRef)); // true (same heap reference)
        System.out.println("str == str2: " + (str == str2));                                               // false (heap vs String Pool)
        System.out.println("str.equals(str2): " + str.equals(str2));                                       // true (String overrides equals)
        System.out.println("stringBuffer.equals(str2): " + stringBuffer.equals(str2));                     // false (different object references)
        System.out.println("str2.equals(stringBuffer): " + str2.equals(stringBuffer));                     // false (different types)
        System.out.println("stringBuffer.toString().equals(stringBuffer2.toString()): "
                + stringBuffer.toString().equals(stringBuffer2.toString()));                               // true (content comparison as Strings)
        System.out.println("stringBuffer.toString().equals(str2): "
                + stringBuffer.toString().equals(str2));                                                   // true (content comparison as Strings)
        System.out.println();
        System.out.println(stringBuffer.capacity());
        // Append to the string
        stringBuffer.append(" World");
        System.out.println("After Appending: " + stringBuffer);

        // Insert at a specific index
        stringBuffer.insert(0, "Java ");
        System.out.println("After Inserting at Index 0: " + stringBuffer);

        // Replace a portion of the string
        stringBuffer.replace(6, 11, "Universe");
        System.out.println("After Replacing: " + stringBuffer);

        // Delete a portion of the string
        stringBuffer.delete(0, 5);
        System.out.println("After Deleting: " + stringBuffer);

        // Reverse the string
        stringBuffer.reverse();
        System.out.println("After Reversing: " + stringBuffer);

        
    }
}

/*
StringBuffer stringBuffer = new StringBuffer("Hello");
A new object is created on the heap for the StringBuffer.
The contents "Hello" are stored in a mutable memory space, allowing changes to the content.
System.identityHashCode(stringBuffer) prints a unique value representing the object address in the heap.

String str = stringBuffer.toString();
The toString() method converts the content of the StringBuffer into a new immutable String object.
This String is created on the heap, not in the string pool, even if "Hello" already exists in the pool.
The System.identityHashCode(str) will print a unique value for this heap-based String object.

String str2 = "Hello";
The literal "Hello" is stored in the string pool.
Since it's a literal, it directly points to the pooled "Hello" instance.
System.identityHashCode(str2) will show the hash code for the shared string in the pool.

String str3 = new String("Hello");
The literal "Hello" is first retrieved from the string pool (if already present).
Then, a new String object is explicitly created in the heap with the same content as "Hello".
System.identityHashCode(str3) will print a distinct value because str3 refers to a separate object in the heap, even though its content matches "Hello".

Why does stringBuffer.equals(stringBuffer2) return false?
- StringBuffer is mutable and does NOT override Object.equals() (or Object.hashCode()).
- Therefore, StringBuffer.equals() behaves the same as ==: it compares object references
  (memory addresses on the heap), NOT the character contents.
- Even though stringBuffer and stringBuffer2 both hold "Hello", each `new StringBuffer("Hello")`
  allocates a separate object on the heap with its own identityHashCode, so both == and equals()
  return false.
- stringBufferRef = stringBuffer copies the reference (no new object is allocated). Both variables
  point to the exact same heap object, so both == and equals() return true.
- By contrast, String overrides equals() to compare character content:
  str (heap) and str2 (String Pool) have different references (str == str2 is false),
  yet str.equals(str2) is true.
- Comparing a String and a StringBuffer directly with equals() returns false in both directions:
  stringBuffer.equals(str2) uses Object.equals() (different references), and
  str2.equals(stringBuffer) checks instanceof String first (different types).
- To compare the text inside two StringBuffers (or a StringBuffer and a String), convert with
  toString() and call String.equals() (e.g. stringBuffer.toString().equals(stringBuffer2.toString())).
 */