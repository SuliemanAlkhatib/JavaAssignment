public class Rescue {
    int x;
    int y;
    int ambulance;
    int gas;
    int medicine;
    int food;
    Rescue(int x,int y,int population){
        this.x = x;
        this.y = y;
        this.food = population/250;
        this.medicine = population/500;
        this.ambulance = population/1000;
        this.gas = population/100; 
    }
}
