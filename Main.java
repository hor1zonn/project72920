package Animals;

public class Main {
    public static void main(String[] args) {
        System.out.println("72920\n");
        
        Animal[] animals = new Animal[6];
        animals[0] = new Tiger("Sherhan", 12, 220.0, "Orange", "Black stripes");
        animals[1] = new Elephant("Dumbo", 5, 5000.0, "Grey", "Very Long");
        animals[2] = new Parrot("Rio", 5, 0.9, "Colorful", "100 words");
        animals[3] = new Penguin("Skipper", 3, 25.0, "Black and White", "South Pole");
        animals[4] = new Dolphin("Estripper", 8, 200.0, "Smooth", "Extremely High");
        animals[5] = new Octopus("Anky", 5, 15.0, "None", 9);
        
        System.out.println("animal Array - Basic Information");
        for (Animal animal : animals) {
            System.out.println(animal.toString());
            animal.eat();
            animal.getVoice();
            System.out.println();
        }
        

        System.out.println("AnimalMove Interface");
        for (Animal animal : animals) {
            animal.move();
        }
        System.out.println();
        
        System.out.println("AnimalName Interface");
        for (Animal animal : animals) {
            AnimalName.name(animal.getName());
        }
        System.out.println();
        

        System.out.println("AnimalBehavior Interface - sleep() method");
        System.out.println("Array with Tiger, Parrot, and Dolphin:");
        AnimalBehavior[] behaviorAnimals = new AnimalBehavior[3];
        behaviorAnimals[0] = new Tiger("Raja", 5, 180.0, "Orange", "Unique pattern");
        behaviorAnimals[1] = new Parrot("Polly", 4, 0.8, "Green", "200 words");
        behaviorAnimals[2] = new Dolphin("Echo", 6, 180.0, "Smooth", "High");
        
        for (int i = 0; i < behaviorAnimals.length; i++) {
            System.out.println("Index " + i + ":");
            behaviorAnimals[i].sleep();
        }
        System.out.println();
        
        System.out.println("all Animals Sleep Method");
        AnimalBehavior[] allBehaviorAnimals = new AnimalBehavior[6];
        allBehaviorAnimals[0] = (Tiger) animals[0];
        allBehaviorAnimals[1] = (Elephant) animals[1];
        allBehaviorAnimals[2] = (Parrot) animals[2];
        allBehaviorAnimals[3] = (Penguin) animals[3];
        allBehaviorAnimals[4] = (Dolphin) animals[4];
        allBehaviorAnimals[5] = (Octopus) animals[5];
        
        for (AnimalBehavior animal : allBehaviorAnimals) {
            animal.sleep();
        }
        System.out.println();

        System.out.println("Specific Methods Demonstration");
        Tiger tiger = (Tiger) animals[0];
        tiger.stalk();
        
        Elephant elephant = (Elephant) animals[1];
        elephant.sprayWater();
        
        Parrot parrot = (Parrot) animals[2];
        parrot.mimicSounds();
        
        Penguin penguin = (Penguin) animals[3];
        penguin.slide();
        
        Dolphin dolphin = (Dolphin) animals[4];
        dolphin.jump();
        
        Octopus octopus = (Octopus) animals[5];
        octopus.changeColor();
        
        System.out.println("\nprogram finished successfully");
    }
}