package Animals;

class Octopus extends Fish implements AnimalBehavior {
    private int numberOfArms;
    
    public Octopus() {
        super();
        this.numberOfArms = 8;
    }
    
    public Octopus(String name, int age, double weight, String scaleType, int numberOfArms) {
        super(name, age, weight, scaleType);
        this.numberOfArms = numberOfArms;
    }
    
    public Octopus(String name, int age, String scaleType) {
        super(name, age, scaleType);
        this.numberOfArms = 8;
    }
    
    public int getNumberOfArms() { return numberOfArms; }
    public void setNumberOfArms(int numberOfArms) { this.numberOfArms = numberOfArms; }
    
    @Override
    public void eat() {
        System.out.println(name + " the octopus is eating crabs and mollusks");
    }
    
    @Override
    public void getVoice() {
        System.out.println(name + " makes quiet water sounds");
    }
    
    @Override
    public void sleep() {
        System.out.println(name + " the octopus is sleeping in a cave");
    }
    
    @Override
    public void move() {
        System.out.println(name + " the Octopus jets through water");
    }
    
    public void changeColor() {
        System.out.println(name + " is changing color for camouflage");
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Number of Arms: " + numberOfArms;
    }
}