package Animals;

class Elephant extends Mammal implements AnimalBehavior {
    private String tuskLength;
    
    public Elephant() {
        super();
        this.tuskLength = "Long";
    }
    
    public Elephant(String name, int age, double weight, String furColor, String tuskLength) {
        super(name, age, weight, furColor);
        this.tuskLength = tuskLength;
    }
    
    public Elephant(String name, int age, String furColor) {
        super(name, age, furColor);
        this.tuskLength = "Long";
    }
    
    public String getTuskLength() { return tuskLength; }
    public void setTuskLength(String tuskLength) { this.tuskLength = tuskLength; }
    
    @Override
    public void eat() {
        System.out.println(name + " the elephant is eating grass and leaves");
    }
    
    @Override
    public void getVoice() {
        System.out.println(name + " says: Trumpet! Trumpet!");
    }
    
    @Override
    public void sleep() {
        System.out.println(name + " the elephant is sleeping standing up");
    }
    
    @Override
    public void move() {
        System.out.println(name + " the Elephant walks heavily");
    }
    
    public void sprayWater() {
        System.out.println(name + " is spraying water with its trunk");
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Tusk Length: " + tuskLength;
    }
}