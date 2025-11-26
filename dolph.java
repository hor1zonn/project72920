package Animals;

class Dolphin extends Fish implements AnimalBehavior {
    private String intelligence;
    
    public Dolphin() {
        super();
        this.intelligence = "Very High";
    }
    
    public Dolphin(String name, int age, double weight, String scaleType, String intelligence) {
        super(name, age, weight, scaleType);
        this.intelligence = intelligence;
    }
    
    public Dolphin(String name, int age, String scaleType) {
        super(name, age, scaleType);
        this.intelligence = "Very High";
    }
    
    public String getIntelligence() { return intelligence; }
    public void setIntelligence(String intelligence) { this.intelligence = intelligence; }
    
    @Override
    public void eat() {
        System.out.println(name + " the dolphin is eating fish and squid");
    }
    
    @Override
    public void getVoice() {
        System.out.println(name + " says: Click! Click! Whistle!");
    }
    
    @Override
    public void sleep() {
        System.out.println(name + " the dolphin is sleeping with half its brain");
    }
    
    @Override
    public void move() {
        System.out.println(name + " the Dolphin swims gracefully");
    }
    
    public void jump() {
        System.out.println(name + " is jumping out of the water");
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Intelligence: " + intelligence;
    }
}