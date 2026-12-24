import java.util.*;
import java.lang.Math;

public class Grid {
    public List<Metropolitano> sites;
    public List<Rescue> stations;
    double bestAvg = ;
    int n = 200;
    Grid(int n){
        this.n = n;
        sites = new ArrayList<>();
        stations = new ArrayList<>();
    }
    Grid(){
        sites = new ArrayList<>();
        stations = new ArrayList<>();
    }
    static double distance(Metropolitano c,int x,int y){
        return Math.sqrt(Math.pow(c.x+x,2)+Math.pow(c.y+y,2));
    }
    void findBlocks(int siteIndex,int[][] assignedBlocks){
        if(siteIndex==sites.size()){

        }
    }
    void disBF(int staCount){
        float bestAvg = n*n;
        List<Metropolitano> copy = List.copyOf(sites);
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                int citiesPerStat = sites.size()/staCount;
                Map<Metropolitano,Double> distances = new HashMap<>();
                for(Metropolitano c:copy){
                    distances.put(c,distance(c, i, j));
                }


            }
        }
    }
    void disDQ(int staCount){
        
    }
}
