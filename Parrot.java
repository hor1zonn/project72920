package Animals;

class Parrot extends Bird implements AnimalBehavior {
    private String vocabulary;
    
    public Parrot() {
        super();
        this.vocabulary = "50 words";
    }
    
    public Parrot(String name, int age, double weight, String featherColor, String vocabulary) {
        super(name, age, weight, featherColor);
        this.vocabulary = vocabulary;
    }
    
    public Parrot(String name, int age, String featherColor) {
        super(name, age, featherColor);
        this.vocabulary = "50 words";
    }
    
    public String getVocabulary() { return vocabulary; }
    public void setVocabulary(String vocabulary) { this.vocabulary = vocabulary; }
    
    @Override
    public void eat() {
        System.out.println(name + " the parrot is eating fruits and nuts");
    }
    
    @Override
    public void getVoice() {
        System.out.println(name + " says: Hello! Hello! Squawk!");
    }
    
    @Override
    public void sleep() {
        System.out.println(name + " the parrot is sleeping on a perch");
    }
    
    @Override
    public void move() {
        System.out.println(name + " the Parrot flies with colorful wings");
    }
    
    public void mimicSounds() {
        System.out.println(name + " is mimicking human speech");
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Vocabulary: " + vocabulary;
    }
}