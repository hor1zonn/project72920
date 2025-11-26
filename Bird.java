package Animals;

class Bird extends Animal {
    protected String featherColor;
    
    public Bird() {
        super();
        this.featherColor = "Grey";
    }
    
    public Bird(String name, int age, double weight, String featherColor) {
        super(name, age, weight);
        this.featherColor = featherColor;
    }
    
    public Bird(String name, int age, String featherColor) {
        super(name, age);
        this.featherColor = featherColor;
    }
    
    public String getFeatherColor() { return featherColor; }
    public void setFeatherColor(String featherColor) { this.featherColor = featherColor; }
    
    @Override
    public void eat() {
        System.out.println(name + " the bird is eating seeds");
    }
    
    @Override
    public void getVoice() {
        System.out.println(name + " chirps melodiously");
    }
    
    public void buildNest() {
        System.out.println(name + " is building a nest");
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Feather Color: " + featherColor;
    }
    @Override
public void sleep() {
    System.out.println(name + " is sleeping");
}

}

