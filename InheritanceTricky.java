public class InheritanceTricky {
    public static void main(String[] args) {
        Papa papa = new Papa(50,"Papa");
        papa.speak();
        papa.maar();

        Beta beta = new Beta(1, "Beta-1");
        beta.speak();
        beta.rona();
        beta.maar();

        Papa papa2 = new Beta(2,"Beta-2");
        papa2.speak();
        papa2.maar();

        // papa2.rona is not accessible
        ((Beta)papa2).rona();

    }
}
class Papa{
    int age;
    String name;
    Papa(){
        System.out.println("in Papa default constructor");
    }
    Papa(int age, String name){
        this.age = age;
        this.name = name;
    }
    void speak(){
        System.out.println("I am Papa My name is " + this.name + " and my age is " + this.age);
    }
    void maar(){
        System.out.println("Papa maarega");
    }
}
class Beta extends Papa{
    int age;
    String name;
    void speak(){
        System.out.println("I am Beta My name is " + this.name + " and my age is " + this.age);
    }
    void rona(){
        System.out.println("Beta royega");
    }
    Beta(int age, String name){
        this.age = age;
        this.name = name;
    }
}
