public class City extends Metropolitano{
    int population;
    City(int x,int y,int population){
        super(x,y);
        this.population = Math.min(population,15001);
    }
    void toggleDisaster(){
        this.underFire = this.underFire? false:true;
    }
}
