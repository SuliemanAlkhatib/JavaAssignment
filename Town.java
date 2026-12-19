public class Town extends Metropolitano {
    int population;
    Town(int x,int y,int population){
        super(x,y);
        this.population = Math.max(population,15000);
    }
    void toggleDisaster(){
        this.underFire = this.underFire? false:true;
    }
}
