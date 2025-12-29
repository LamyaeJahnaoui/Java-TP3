
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Annuaire {

    // HashMap : clé = nom, valeur = Contact
    private Map<String, Contact> contacts;

    public Annuaire() {
        contacts = new HashMap<>();
    }

    // Ajouter un contact
    public void ajouterContact(Contact contact) {
        contacts.put(contact.getNom(), contact);
    }

    // Rechercher un contact par nom
    public Contact rechercherContact(String nom) {
        return contacts.get(nom);
    }

    // Supprimer un contact
    public void supprimerContact(String nom) {
        contacts.remove(nom);
    }

    // Afficher tous les contacts par ordre alphabétique
    public void afficherContactsTries() {
        TreeMap<String, Contact> treeMap = new TreeMap<>(contacts);

        System.out.println("Contacts par ordre alphabétique :");
        for (Contact c : treeMap.values()) {
            System.out.println(c);
        }
    }

    // Test dans le main
    public static void main(String[] args) {

        Annuaire annuaire = new Annuaire();

        // Ajout de 5 contacts
        annuaire.ajouterContact(new Contact("Ali", "0612345678"));
        annuaire.ajouterContact(new Contact("Sami", "0623456789"));
        annuaire.ajouterContact(new Contact("Nora", "0634567890"));
        annuaire.ajouterContact(new Contact("Yassine", "0645678901"));
        annuaire.ajouterContact(new Contact("Biran", "0656789012"));

        // Recherche
        System.out.println("Recherche de Sami :");
        System.out.println(annuaire.rechercherContact("Sami"));

        // Affichage trié
        System.out.println();
        annuaire.afficherContactsTries();

        // Suppression
        System.out.println("\nSuppression de Nora");
        annuaire.supprimerContact("Nora");

        // Affichage après suppression
        System.out.println();
        annuaire.afficherContactsTries();
    }
}
