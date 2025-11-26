package Animals;

class Penguin extends Bird implements AnimalBehavior {
    private String habitat;
    
    public Penguin() {
        super();
        this.habitat = "Antarctica";
    }
    
    public Penguin(String name, int age, double weight, String featherColor, String habitat) {
        super(name, age, weight, featherColor);
        this.habitat = habitat;
    }
    
    public Penguin(String name, int age, String featherColor) {
        super(name, age, featherColor);
        this.habitat = "Antarctica";
    }
    
    public String getHabitat() { return habitat; }
    public void setHabitat(String habitat) { this.habitat = habitat; }
    
    @Override
    public void eat() {
        System.out.println(name + " the penguin is eating fish");
    }
    
    @Override
    public void getVoice() {
        System.out.println(name + " says: Waak! Waak!");
    }
    
    @Override
    public void sleep() {
        System.out.println(name + " the penguin is sleeping on ice");
    }
    
    @Override
    public void move() {
        System.out.println(name + " the penguin waddles and swims");
    }
    
    public void slide() {
        System.out.println(name + " sliding on its belly across the ice");
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Habitat: " + habitat;
    }
}