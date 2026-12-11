package champollion;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Un enseignant est caractérisé par les informations suivantes : son nom, son adresse email, et son service prévu,
 * et son emploi du temps.
 */
public class Enseignant extends Personne {

    // TODO : rajouter les autres méthodes présentes dans le diagramme UML
    private final Map<UE, ServicePrevu> servicesPrevus = new HashMap<>();
    private final List<Intervention> interventions = new ArrayList<>();
    public Enseignant(String nom, String email) {
        super(nom, email);
    }

    /**
     * Calcule le nombre total d'heures prévues pour cet enseignant en "heures équivalent TD" Pour le calcul : 1 heure
     * de cours magistral vaut 1,5 h "équivalent TD" 1 heure de TD vaut 1h "équivalent TD" 1 heure de TP vaut 0,75h
     * "équivalent TD"
     *
     * @return le nombre total d'heures "équivalent TD" prévues pour cet enseignant, arrondi à l'entier le plus proche
     *
     */
    public int heuresPrevues(){
        double total = 0;
        for (ServicePrevu service : servicesPrevus.values()){
            total += service.heuresEquivalentTD();
        }
        return (int) Math.round(total); }

    /**
     * Calcule le nombre total d'heures prévues pour cet enseignant dans l'UE spécifiée en "heures équivalent TD" Pour
     * le calcul : 1 heure de cours magistral vaut 1,5 h "équivalent TD" 1 heure de TD vaut 1h "équivalent TD" 1 heure
     * de TP vaut 0,75h "équivalent TD"
     *
     * @param ue l'UE concernée
     * @return le nombre total d'heures "équivalent TD" prévues pour cet enseignant, arrondi à l'entier le plus proche
     *
     */
    public int heuresPrevuesPourUE(UE ue){
        ServicePrevu service = servicesPrevus.get(ue);
        if (service == null) {
            return 0;}
        return (int) Math.round(service.heuresEquivalentTD());
    }


    /**
     * Ajoute un enseignement au service prévu pour cet enseignant
     *
     * @param ue l'UE concernée
     * @param volumeCM le volume d'heures de cours magistral
     * @param volumeTD le volume d'heures de TD
     * @param volumeTP le volume d'heures de TP
     */
    public void ajouteEnseignement(UE ue, int volumeCM, int volumeTD, int volumeTP){
        ServicePrevu service = servicesPrevus.get(ue);
        if (service == null) {
            servicesPrevus.put(ue, new ServicePrevu(volumeCM, volumeTD, volumeTP));} 
        else{
            service.ajoute(volumeCM, volumeTD, volumeTP);
        }
    }
    public boolean enSousService(){
        return heuresPrevues() < 192;
    }

    public void ajouteIntervention(Intervention inter){
        if (resteAPlanifier(inter.getMatiere(), inter.getType()) < inter.getDuree()) {
            throw new IllegalArgumentException(
                "Cette intervention dépasse le service prévu pour cette UE et ce type");}
        interventions.add(inter);
    }
    public int resteAPlanifier(UE ue, TypeIntervention type) {
        ServicePrevu service = servicesPrevus.get(ue);
        int prevu = (service == null) ? 0 : service.getVolume(type);

        int planifie = 0;
        for (Intervention inter : interventions) {
            if (inter.getMatiere() == ue && inter.getType() == type) {
                planifie += inter.getDuree();
            }
        }
        return prevu - planifie;
    }
}
