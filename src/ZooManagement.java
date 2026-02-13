public class ZooManagement {
    int nbrCages;
    String zooName;
    ZooManagement(){
        zooName="my zoo";
        nbrCages=20;
    };
    ZooManagement(String zooName ,int nbrCages){
        this.zooName=zooName;
        this.nbrCages=nbrCages;
    }
    @Override
    public String toString(){
        return zooName+" comporte "+nbrCages+" cages ";
    }
}
