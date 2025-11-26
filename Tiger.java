package Animals;

class Tiger extends Mammal implements AnimalBehavior {
    private String stripePattern;
    
    public Tiger() {
        super();
        this.stripePattern = "Vertical";
    }
    
    public Tiger(String name, int age, double weight, String furColor, String stripePattern) {
        super(name, age, weight, furColor);
        this.stripePattern = stripePattern;
    }
    
    public Tiger(String name, int age, String furColor) {
        super(name, age, furColor);
        this.stripePattern = "Vertical";
    }
    
    public String getStripePattern() { return stripePattern; }
    public void setStripePattern(String stripePattern) { this.stripePattern = stripePattern; }
    
    @Override
    public void eat() {
        System.out.println(name + " the tiger is hunting and eating meat");
    }
    
    @Override
    public void getVoice() {
        System.out.println(name + " says: Roar! Roar!");
    }
    
    @Override
    public void sleep() {
        System.out.println(name + " the tiger is sleeping in the jungle shade");
    }
    
    @Override
    public void move() {
        System.out.println(name + " the Tiger prowls silently");
    }
    
    public void stalk() {
        System.out.println(name + " is stalking its prey");
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Stripe Pattern: " + stripePattern;
    }
}