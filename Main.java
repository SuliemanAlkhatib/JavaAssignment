public class Main{
    public static void main(String[] args){
        Grid grid = new Grid();

        grid.sites.add(new City(2, 3, 5000));
        grid.sites.add(new Town(8, 5, 2000));
        grid.sites.add(new City(12, 9, 8000));
        grid.sites.add(new Town(18, 12, 3000));
        grid.sites.add(new City(5, 15, 6000));

        grid.stations.add(
                new Rescue(0, 0, 5000, 15, 3)
        );

        grid.stations.add(
                new Rescue(15, 15, 7000, 10, 2)
        );

        grid.disBF(grid.stations.size());
    }
}