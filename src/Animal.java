public abstract class Animal {

    static int animalsCount = 0;
    String name;

    public Animal(String name) {
        this.name = name;
        animalsCount++;
    }

    public abstract void run(int distance);
}