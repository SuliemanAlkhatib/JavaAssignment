public class Main{
    public static void main(String[] args){
        Grid m = new Grid(300);
        m.sites.add(new City(80,200,100000));
        m.sites.add(new City(100,220,100000));
        m.sites.add(new City(100,30,100000));
        m.sites.add(new City(250,400,100000));
        m.sites.add(new City(0,110,100000));
        m.sites.add(new City(30,90,100000));
        m.disBF(2);
    }
}