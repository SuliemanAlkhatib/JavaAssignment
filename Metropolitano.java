public abstract class Metropolitano{
    int id;
    static int counter=0;
    int x;
    int y;
    boolean underFire = false;
    Metropolitano(int x,int y){
        this.x = x;
        this.y = y;
        counter++;
        id = counter;
    }
    abstract void toggleDisaster();

}