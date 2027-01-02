public class Main{
    public static void main(String[] args){
        Grid m = new Grid(300);
        m.sites.add(new City(80,200,100000));
        m.sites.add(new City(10,220,100000));
        m.sites.add(new City(10,30,100000));
        m.sites.add(new City(100,140,100000));
        m.sites.add(new City(0,110,100000));
        m.disBF(2);
        m.path();
    }
}