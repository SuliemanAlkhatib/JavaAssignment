import java.util.*;
import java.lang.Math;

public class Grid {
    public List<Metropolitano> sites;
    public List<Rescue> stations;
    
    double bestAvg = Double.MAX_VALUE;
    int[][] bestAss;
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
    void findBlocks(int siteIndex,int[][] assignedBlocks,int nPr,int block,int housen){
        if(siteIndex==sites.size()){
            long ssum = 0;
            int js = 0;
            for(int i=0;i<assignedBlocks.length;i++){
                
                int east = sites.get(assignedBlocks[i][0]).x;
                int west = sites.get(assignedBlocks[i][0]).x;
                int north = sites.get(assignedBlocks[i][0]).y;
                int south = sites.get(assignedBlocks[i][0]).y;
                for(int j=0;j<assignedBlocks[i].length;j++){
                    if(sites.get(assignedBlocks[i][j]).x<west){
                        west = sites.get(assignedBlocks[i][j]).x;
                    }
                    else if(sites.get(assignedBlocks[i][j]).x>east){
                        east= sites.get(assignedBlocks[i][j]).x;
                    }
                    if(sites.get(assignedBlocks[i][j]).y>north){
                        north = sites.get(assignedBlocks[i][j]).y;
                    }
                    if(sites.get(assignedBlocks[i][j]).y<south){
                        south = sites.get(assignedBlocks[i][j]).y;
                    }
                }
                long space = (east-west)*(north-south);
                ssum += space;
                js++;
            }
            double avg = ssum/js;
            if(avg>bestAvg){
                bestAvg = avg;
                bestAss = assignedBlocks;
            }
            return;
        }
        for(int i=0;i<sites.size();i++){
            boolean available = true;
            for(int j=0;j<assignedBlocks.length;j++){
                for(int k=0;k<assignedBlocks[j].length;k++){
                    if(i==assignedBlocks[j][k]){
                        available = false;
                    }
                }
            }
            if(!available) continue;
            assignedBlocks[block][housen] = i;
            if(housen+1==nPr){
                housen = 0;
                block++;
            }else{
                housen++;
            }
            findBlocks(siteIndex+1,assignedBlocks,nPr,block,housen);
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
