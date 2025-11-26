package Animals;

interface AnimalMove {
    default void move() {
        System.out.println(this.getClass().getSimpleName() + " moves in some way");
    }
}