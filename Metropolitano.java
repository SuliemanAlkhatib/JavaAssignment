public abstract class Metropolitano{
    int x;
    int y;
    boolean underFire = false;
    Metropolitano(int x,int y){
        this.x = x;
        this.y = y;
    }
    abstract void toggleDisaster();

}