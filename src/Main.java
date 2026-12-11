public class Main {

    public static void main(String[] args) {

        Animal[] animals = {
                new Cat("барсик"),
                new Dog("жора"),
                new Cat("мурзик"),
                new Dog("тузик"),
                new Cat("пушок"),
                new Dog("шарик"),
                new Cat("матроскин")
        };

        System.out.println("Проверка бега:");
        animals[0].run(150);
        animals[1].run(450);
        animals[2].run(250);
        animals[3].run(550);

        System.out.println("\nКоличество созданных животных:");
        System.out.println("Котов: " + Cat.catsCount);
        System.out.println("Собак: " + Dog.dogsCount);
        System.out.println("Всего животных: " + Animal.animalsCount);

        System.out.println("\nПроверка плавания:");
        for (Animal animal : animals) {
            if (animal instanceof Swimmable) {
                Swimmable swimmer = (Swimmable) animal;
                swimmer.swim(5);
            }
        }
    }
}