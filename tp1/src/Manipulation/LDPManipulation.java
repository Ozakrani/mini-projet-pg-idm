package Manipulation;

import java.util.HashMap;
import java.util.Map;

import org.eclipse.emf.common.util.TreeIterator;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.XMLResource;
import org.eclipse.emf.ecore.xmi.XMLResource.XMLMap;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.eclipse.emf.ecore.xmi.impl.XMLMapImpl;

import LDP.Activite;
import LDP.LDPFactory;
import LDP.LDPPackage;
import LDP.Processus;

public class LDPManipulation {

    /**
     * Sauvegarde un modèle dans un fichier XMI
     */
    public void sauverModele(String uri, EObject root) {
        Resource resource = null;
        try {
            URI uriUri = URI.createURI(uri);
            Resource.Factory.Registry.INSTANCE.getExtensionToFactoryMap()
                .put("xmi", new XMIResourceFactoryImpl());
            resource = (new ResourceSetImpl()).createResource(uriUri);
            resource.getContents().add(root);
            resource.save(null);
            System.out.println("✓ Modèle sauvegardé : " + uri);
        } catch (Exception e) {
            System.err.println("ERREUR sauvegarde du modèle : " + e);
            e.printStackTrace();
        }
    }

    /**
     * Charge un modèle depuis un fichier XMI
     */
    public Resource chargerModele(String uri, EPackage pack) {
        Resource resource = null;
        try {
            URI uriUri = URI.createURI(uri);
            Resource.Factory.Registry.INSTANCE.getExtensionToFactoryMap()
                .put("xmi", new XMIResourceFactoryImpl());
            resource = (new ResourceSetImpl()).createResource(uriUri);
            XMLResource.XMLMap xmlMap = new XMLMapImpl();
            xmlMap.setNoNamespacePackage(pack);
            Map<String, XMLMap> options = new HashMap<String, XMLMap>();
            options.put(XMLResource.OPTION_XML_MAP, xmlMap);
            resource.load(options);
            System.out.println("✓ Modèle chargé : " + uri);
        } catch (Exception e) {
            System.err.println("ERREUR chargement du modèle : " + e);
            e.printStackTrace();
        }
        return resource;
    }

    

    /**
     * EXERCICE 2 : Exécute le processus pas-à-pas
     * Change l'activité courante pour passer à la suivante
     */
    public void executerPasAPas(Processus proc, String fichierSortie) {
        if (proc.getActiviteCourante() == null) {
            // Première exécution : démarrer au début
            if (proc.getDebut() != null && proc.getDebut().getReference() != null) {
                proc.setActiviteCourante(proc.getDebut().getReference());
                System.out.println("→ Démarrage du processus à : " + 
                    proc.getActiviteCourante().getName());
            } else {
                System.err.println("Erreur : pas d'activité de début définie !");
                return;
            }
        } else {
            // Passer à l'activité suivante
            Activite suivante = proc.getActiviteCourante().getSuivante();
            
            if (suivante != null) {
                proc.setActiviteCourante(suivante);
                System.out.println("→ Passage à l'activité suivante : " + 
                    suivante.getName());
            } else {
                System.out.println("→ Fin du processus atteinte !");
                proc.setActiviteCourante(null); // Optionnel : réinitialiser
            }
        }
        
        // Sauvegarder le modèle après chaque pas
        sauverModele(fichierSortie, proc);
    }

    /**
     * EXERCICE 3 : Ajoute une nouvelle activité après une activité existante
     * @param proc Le processus
     * @param nomExistant Le nom de l'activité après laquelle insérer
     * @param nomNouvelle Le nom de la nouvelle activité à créer
     */
    public void ajouterActivite(Processus proc, String nomExistant, String nomNouvelle) {
        // 1. Chercher l'activité existante
        Activite existante = null;
        for (Activite act : proc.getActivites()) {
            if (act.getName().equals(nomExistant)) {
                existante = act;
                break;
            }
        }
        
        if (existante == null) {
            System.err.println("Erreur : activité '" + nomExistant + "' non trouvée !");
            return;
        }
        
        // 2. Créer la nouvelle activité via la Factory
        Activite nouvelle = LDPFactory.eINSTANCE.createActivite();
        nouvelle.setName(nomNouvelle);
        
        // 3. Insérer dans la séquence
        Activite suivante = existante.getSuivante();
        
        // Lier avec l'activité existante
        existante.setSuivante(nouvelle);
        nouvelle.setPrecedente(existante);
        
        // Si l'activité existante avait une suivante, la reconnecter
        if (suivante != null) {
            nouvelle.setSuivante(suivante);
            suivante.setPrecedente(nouvelle);
        } else {
            // Si l'activité existante était la dernière, mettre à jour la fin
            if (proc.getFin() != null) {
                proc.getFin().setReference(nouvelle);
            }
        }
        
        // 4. Ajouter la nouvelle activité à la liste du processus
        proc.getActivites().add(nouvelle);
        
        System.out.println("✓ Activité '" + nomNouvelle + "' ajoutée après '" + 
            nomExistant + "'");
    }

    /**
     * Méthode main pour tester
     */
    public static void main(String[] args) {
        LDPManipulation manip = new LDPManipulation();
        
        // Charger le modèle
        Resource resource = manip.chargerModele("models/Processus.xmi", LDPPackage.eINSTANCE);
        
        if (resource == null) {
            System.err.println("Erreur : impossible de charger le modèle");
            return;
        }
        
        // Récupérer l'instance du Processus
        TreeIterator<EObject> it = resource.getAllContents();
        Processus proc = null;
        
        while (it.hasNext()) {
            EObject obj = it.next();
            if (obj instanceof Processus) {
                proc = (Processus) obj;
                break;
            }
        }
        
        if (proc == null) {
            System.err.println("Erreur : pas de processus trouvé dans le modèle");
            return;
        }
        
    }
}
