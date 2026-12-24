//import java.util.*;
//import java.lang.Math;
//
//public class Grid {
//    public List<Metropolitano> sites;
//    public List<Rescue> stations;
//    int n = 200;
//    Grid(int n){
//        this.n = n;
//        sites = new ArrayList<>();
//        stations = new ArrayList<>();
//    }
//    Grid(){
//        sites = new ArrayList<>();
//        stations = new ArrayList<>();
//    }
//    static double distance(Metropolitano c,int x,int y){
//        return Math.sqrt(Math.pow(c.x+x,2)+Math.pow(c.y+y,2));
//    }
//    void disBF(int staCount){
//        float bestAvg = n*n;
//        List<Metropolitano> copy = List.copyOf(sites);
//        for(int i=0;i<n;i++){
//            for(int j=0;j<n;j++){
//                int citiesPerStat = sites.size()/staCount;
//                Map<Metropolitano,Double> distances = new HashMap<>();
//                for(Metropolitano c:copy){
//                    distances.put(c,distance(c, i, j));
//                }
//
//
//            }
//        }
//    }
//}


import java.util.*;
import java.lang.Math;

public class Grid {

    public List<Metropolitano> sites;
    public List<Rescue> stations;

    int n = 200;

    double bestCost;
    int[] bestAssignment;
    boolean foundSolution;

    Grid(int n) {
        this.n = n;
        sites = new ArrayList<>();
        stations = new ArrayList<>();
    }

    Grid() {
        sites = new ArrayList<>();
        stations = new ArrayList<>();
    }
    private void searchAssignments(int siteIndex, int staCount, double currentCost, int[] currentAssignment, int[] assignedCount) {

        if (siteIndex == sites.size()) {

            if (currentCost < bestCost) {

                bestCost = currentCost;

                bestAssignment = currentAssignment.clone();

                foundSolution = true;
            }

            return;
        }

        for (int i = 0; i < staCount; i++) {

            Metropolitano site = sites.get(siteIndex);
            Rescue station = stations.get(i);

            double d = distance(site, station);

            if (d <= station.serviceRange && assignedCount[i] < station.maxRegions) {

                currentAssignment[siteIndex] = i;

                assignedCount[i]++;

                searchAssignments(siteIndex + 1, staCount, currentCost + d, currentAssignment, assignedCount);

                assignedCount[i]--;
            }
        }
    }

    static double distance(Metropolitano site, Rescue station) {

        double dx = site.x - station.x;
        double dy = site.y - station.y;

        return Math.sqrt(dx * dx + dy * dy);
    }

    void disBF(int staCount) {

        if (sites.isEmpty()) {
            System.out.println("There are no sites.");
            return;
        }

        if (staCount <= 0 || staCount != stations.size()) {
            System.out.println("Invalid number of stations.");
            return;
        }

        bestCost = Double.MAX_VALUE;
        foundSolution = false;

        bestAssignment = new int[sites.size()];

        int[] currentAssignment = new int[sites.size()];
        int[] assignedCount = new int[staCount];

        searchAssignments(0,staCount, 0, currentAssignment, assignedCount);

        if (!foundSolution) {
            System.out.println("No valid distribution found.");
            return;
        }

        System.out.println("Best Distribution:");

        for (int i = 0; i < sites.size(); i++) {

            Metropolitano site = sites.get(i);

            Rescue station = stations.get(bestAssignment[i]);

            double d = distance(site, station);

            System.out.println("Site " + site.id + " -> Station (" + station.x + ", " + station.y + ")" + " | Distance: " + d);
        }

        System.out.println(
                "Minimum Total Distance: " + bestCost
        );
    }


}
