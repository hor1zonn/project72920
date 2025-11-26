package Animals;

class Fish extends Animal {
    protected String scaleType;
    
    public Fish() {
        super();
        this.scaleType = "Regular";
    }
    
    public Fish(String name, int age, double weight, String scaleType) {
        super(name, age, weight);
        this.scaleType = scaleType;
    }
    
    public Fish(String name, int age, String scaleType) {
        super(name, age);
        this.scaleType = scaleType;
    }
    
    public String getScaleType() { return scaleType; }
    public void setScaleType(String scaleType) { this.scaleType = scaleType; }
    
    @Override
    public void eat() {
        System.out.println(name + " the fish is eating plankton");
    }
    
    @Override
    public void getVoice() {
        System.out.println(name + " makes bubbling sounds");
    }
    
    public void swim() {
        System.out.println(name + " is swimming in water");
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Scale Type: " + scaleType;
    }
    @Override
    public void sleep() {
        System.out.println(name + " is sleeping");
    }

}