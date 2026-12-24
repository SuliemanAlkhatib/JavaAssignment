//public class Rescue {
//    int x;
//    int y;
//    int ambulance;
//    int gas;
//    int medicine;
//    int food;
//    Rescue(int x,int y,int population){
//        this.x = x;
//        this.y = y;
//        this.food = population/250;
//        this.medicine = population/500;
//        this.ambulance = population/1000;
//        this.gas = population/100;
//    }
//}
public class Rescue {
    int x;
    int y;
    int ambulance;
    int gas;
    int medicine;
    int food;
    double serviceRange;
    int maxRegions;

    Rescue(int x, int y, int population,
           double serviceRange, int maxRegions) {

        this.x = x;
        this.y = y;

        this.serviceRange = serviceRange;
        this.maxRegions = maxRegions;

        this.food = population / 250;
        this.medicine = population / 500;
        this.ambulance = population / 1000;
        this.gas = population / 100;
    }
}