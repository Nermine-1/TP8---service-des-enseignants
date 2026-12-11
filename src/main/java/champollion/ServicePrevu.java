package champollion;

public class ServicePrevu {
	// TODO : implémenter cette classe
	private int volumeCM;
    private int volumeTD;
    private int volumeTP;

    public ServicePrevu(int volumeCM, int volumeTD, int volumeTP){
        this.volumeCM = volumeCM;
        this.volumeTD = volumeTD;
        this.volumeTP = volumeTP;
    }

    public void ajoute(int cm, int td, int tp){
        volumeCM += cm;
        volumeTD += td;
        volumeTP += tp;
    }
    public int getVolume(TypeIntervention type) {
        switch (type) {
            case CM: return volumeCM;
            case TD: return volumeTD;
            default: return volumeTP;}
    }
    public double heuresEquivalentTD(){
        return volumeCM * 1.5+volumeTD+ volumeTP* 0.75;
    }
}
