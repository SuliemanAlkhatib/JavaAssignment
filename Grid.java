import java.util.*;
import java.lang.Math;

public class Grid {
    public List<Metropolitano> sites;
    public List<Rescue> stations;
    
    double bestAvg = Double.MAX_VALUE;
    List<List<Integer>> bestAss;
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
    static double distance(Metropolitano c,Metropolitano v){
        return Math.sqrt(Math.pow(c.x-v.x,2)+Math.pow(c.y-v.y,2));
    }
    void findBlocks(int siteIndex,List<List<Integer>> assignedBlocks,int nPr,int block,int housen){
        if(siteIndex==sites.size()){
            long ssum = 0;
            int js = 0;
            for(int i=0;i<assignedBlocks.size();i++){
                
                int east = sites.get(assignedBlocks.get(i).get(0)).x;
                int west = sites.get(assignedBlocks.get(i).get(0)).x;
                int north = sites.get(assignedBlocks.get(i).get(0)).y;
                int south = sites.get(assignedBlocks.get(i).get(0)).y;
                for(int j=0;j<assignedBlocks.get(i).size();j++){
                    if(sites.get(assignedBlocks.get(i).get(j)).x<west){
                        west = sites.get(assignedBlocks.get(i).get(j)).x;
                    }
                    else if(sites.get(assignedBlocks.get(i).get(j)).x>east){
                        east= sites.get(assignedBlocks.get(i).get(j)).x;
                    }
                    if(sites.get(assignedBlocks.get(i).get(j)).y>north){
                        north = sites.get(assignedBlocks.get(i).get(j)).y;
                    }
                    if(sites.get(assignedBlocks.get(i).get(j)).y<south){
                        south = sites.get(assignedBlocks.get(i).get(j)).y;
                    }
                }
                long space = (east-west)*(north-south);
                ssum += space;
                js++;
            }
            double avg = ssum/js;
            if(avg<bestAvg){
                bestAvg = avg;
                bestAss = new ArrayList<>();
                for(List<Integer> i :assignedBlocks){
                    bestAss.add(new ArrayList<>(i));
                }
            }
            return;
        }
        for(int i=0;i<sites.size();i++){
            boolean available = true;
            for(int j=0;j<assignedBlocks.size();j++){
                for(int k=0;k<assignedBlocks.get(j).size();k++){
                    if(i==assignedBlocks.get(j).get(k)){
                        available = false;
                    }
                }
            }
            if(!available) continue;
            assignedBlocks.get(block).add(housen,i);
            int tmp = 0;
            tmp = housen;
            int blockTmp = block;
            if(housen+1==nPr){
                housen = 0;
                block++;
            }else{
                housen++;
            }
            findBlocks(siteIndex+1,assignedBlocks,nPr,block,housen);
            housen = tmp;
            block = blockTmp;
            assignedBlocks.get(blockTmp).remove(tmp);
        }
    }
    void disBF(int staCount){
        if(staCount<1) {
            System.out.println("At least one station is needed");
            return;
        }
        int blocks = (int) Math.ceil(sites.size()/(double)staCount);
        List<List<Integer>> assignedBlocks = new ArrayList<>();
        for(int i=0;i<staCount;i++){
            assignedBlocks.add(new ArrayList<>());
        }
        findBlocks(0, assignedBlocks, blocks, 0, 0);
        for(List<Integer> l:bestAss){
            int center_index = -1;
            double least_distance = Double.MAX_VALUE;

            for(int i=0;i<l.size();i++){

                 int x = l.get(i);
                 double tmp = 0;
                 for(int k:l){
                     if(k!=x){
                         tmp += distance(sites.get(x), sites.get(k));
                     }
                 }
                 if(tmp<least_distance){
                     center_index = x;
                 }
            }
            if(center_index!=-1){
                Rescue r = new Rescue(sites.get(center_index).x,sites.get(center_index).y);
                r.sites.add(sites.get(center_index));
                for(int i:l){
                    if(i==center_index) continue;
                    r.sites.add(sites.get(i));
                }
                this.stations.add(r);
            }
            System.out.println(sites.get(center_index).x+" "+sites.get(center_index).y);
        }
    }
    void dqBlocks(int housesLeft,List<Metropolitano> copy){
        if(housesLeft==0) return;
        List<Metropolitano> tmp = new ArrayList<>(Math.min(3,housesLeft));
        for(int i=0;i<Math.min(3,housesLeft);i++){
            tmp.add(i,copy.get(i));
        }
        Metropolitano sta = tmp.get(0);
        if(housesLeft>1){
        for(Metropolitano c:copy){
            if(!c.equals(sta)){
                for(Metropolitano v:tmp){
                    if(distance(sta, v)>distance(sta, c)){
                        v = c;
                    }
                }
            }
        }
        Rescue r = new Rescue(sta.x,sta.y);
        for(Metropolitano c:tmp){
            r.sites.add(c);
            copy.remove(c);
        }
            this.stations.add(r);
            dqBlocks(housesLeft-tmp.size(), copy);
        }else{
            Rescue r = new Rescue(sta.x,sta.y);
            r.sites.add(sta);
            this.stations.add(r);
        }
    }
    void disDQ(){
        List<Metropolitano> copy = new ArrayList<>();
        for(Metropolitano c:sites){
            copy.add(c);
        }
        dqBlocks(copy.size(), copy);
        for(Rescue r:stations){
            for(Metropolitano c:r.sites){
                System.out.print(c.x+" "+c.y+" ");
            }
            System.out.println();
        }
    }
    double findPath(Rescue c,double min,int depth,List<Integer> p){
        if(depth == c.sites.size()) {
            double dist = 0;
            for(int i=1;i<depth;i++){
                dist += distance(c.sites.get(p.get(i)),c.sites.get(p.get(i-1)));
            }
            if(dist<min){
                c.path = List.copyOf(p);
            }
            return Math.min(dist,min); 
        }
        double minimum = min;
        for(int i=0;i<c.sites.size();i++){
            if(!p.contains(i)){
                p.add(i);
                minimum = Math.min(findPath(c,minimum,depth+1,p),minimum);
                p.remove(Integer.valueOf(i));
            }
        }
        return minimum;
    }

    void path(){
        for(Rescue r:stations){
            List<Integer> p = new ArrayList<>();
            p.add(0);
            System.out.println(findPath(r,Double.MAX_VALUE,1,p));
            for(int i:r.path){
                System.out.print(r.sites.get(i).x+" "+r.sites.get(i).y+" ");
            }
            System.out.println();
        }
    }
}