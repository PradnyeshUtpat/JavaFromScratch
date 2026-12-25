public class String_ {
    public static void main(String[] args) {
        String name = "Pradnyesh"; // We will be using this in this tutorial
        String name2 = "Pradnyesh";

        String n = new String(); // this is what actually happens behind the scenes
        n = "Pradnyesh";

        String n2 = new String("Pradnyesh");

        System.out.println(n); 
        System.out.println(n.indexOf("as")); 
        System.out.println(n.charAt(3));
        System.out.println(n.endsWith("esh")); 
        System.out.println(n.startsWith("Pras"));
        //name = name.concat(" Utpat");
        System.out.println(name);
        System.out.println(name2);
        System.out.println(System.identityHashCode(name));
        System.out.println(System.identityHashCode(name2));
        System.out.println(System.identityHashCode(n));
        System.out.println(System.identityHashCode(n2));

    }
}
