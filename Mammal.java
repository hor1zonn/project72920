package Animals;

class Mammal extends Animal {
    protected String furColor;
    
    public Mammal() {
        super();
        this.furColor = "Brown";
    }
    
    public Mammal(String name, int age, double weight, String furColor) {
        super(name, age, weight);
        this.furColor = furColor;
    }
    
    public Mammal(String name, int age, String furColor) {
        super(name, age);
        this.furColor = furColor;
    }
    
    public String getFurColor() { return furColor; }
    public void setFurColor(String furColor) { this.furColor = furColor; }
    
    @Override
    public void eat() {
        System.out.println(name + " the mammal is eating food");
    }
    
    @Override
    public void getVoice() {
        System.out.println(name + " makes mammal sounds");
    }
    
    public void nurseYoung() {
        System.out.println(name + " is nursing its young");
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Fur Color: " + furColor;
    }
}