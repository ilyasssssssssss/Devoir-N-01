package Devoir01

open class Personne(
    val nom: String,
    val prenom: String,
    val email: String
) {
    open fun afficherInfos() {
        println("Nom: $nom, Prénom: $prenom, Email: $email")
    }
}


class Livre(
    val titre: String,
    val auteur: String,
    val isbn: String,
    var nombreExemplaires: Int
) {
    fun afficherDetails() {
        println("Titre: $titre, Auteur: $auteur, ISBN: $isbn, Exemplaires: $nombreExemplaires")
    }

    fun disponiblePourEmprunt(): Boolean {
        return nombreExemplaires > 0
    }

    fun mettreAJourStock(nouveauStock: Int) {
        nombreExemplaires = nouveauStock
    }
}

class Emprunt(
    val utilisateur: Utilisateur,
    val livre: Livre,
    val dateEmprunt: String,
    var dateRetour: String? = null
) {
    fun afficherDetails() {
        println("Emprunt - Utilisateur: ${utilisateur.nom} ${utilisateur.prenom}, " +
                "Livre: ${livre.titre}, Date emprunt: $dateEmprunt, Date retour: ${dateRetour ?: "Non retourné"}")
    }

    fun retournerLivre(dateRetour: String) {
        this.dateRetour = dateRetour
        livre.mettreAJourStock(livre.nombreExemplaires + 1)
        println("Le livre '${livre.titre}' a été retourné le $dateRetour")
    }
}


class Utilisateur(
    nom: String,
    prenom: String,
    email: String,
    val idUtilisateur: Int
) : Personne(nom, prenom, email) {

    val emprunts: MutableList<Emprunt> = mutableListOf()

    fun emprunterLivre(livre: Livre, dateEmprunt: String) {
        if (livre.disponiblePourEmprunt()) {
            livre.mettreAJourStock(livre.nombreExemplaires - 1)
            val emprunt = Emprunt(this, livre, dateEmprunt)
            emprunts.add(emprunt)
            println("$prenom $nom a emprunté le livre '${livre.titre}' le $dateEmprunt")
        } else {
            println("Le livre '${livre.titre}' n'est pas disponible pour l'emprunt")
        }
    }

    fun afficherEmprunts() {
        println("Emprunts de $prenom $nom :")
        if (emprunts.isEmpty()) {
            println("Aucun emprunt.")
        } else {
            emprunts.forEach { it.afficherDetails() }
        }
    }
}


abstract class GestionBibliotheque {
    val utilisateurs: MutableList<Utilisateur> = mutableListOf()
    val livres: MutableList<Livre> = mutableListOf()

    abstract fun ajouterUtilisateur(utilisateur: Utilisateur)
    abstract fun ajouterLivre(livre: Livre)
    abstract fun afficherTousLesLivres()
}


class Bibliotheque : GestionBibliotheque() {
    override fun ajouterUtilisateur(utilisateur: Utilisateur) {
        utilisateurs.add(utilisateur)
    }

    override fun ajouterLivre(livre: Livre) {
        livres.add(livre)
    }

    override fun afficherTousLesLivres() {
        println("Liste des livres dans la bibliothèque :")
        livres.forEach { it.afficherDetails() }
    }

    fun rechercherLivreParTitre(titre: String): Livre? {
        return livres.find { it.titre.equals(titre)}
    }
}


fun main() {
    val biblio = Bibliotheque()


    val livre1 = Livre("Kotlin pour débutants", "Jean Dupont", "ISBN123", 3)
    val livre2 = Livre("Programmation Android", "Alice Martin", "ISBN456", 2)


    val user1 = Utilisateur("Durand", "Paul", "paul.durand@mail.com", 1)
    val user2 = Utilisateur("Dupuis", "Marie", "marie.dupuis@mail.com", 2)


    biblio.ajouterLivre(livre1)
    biblio.ajouterLivre(livre2)
    biblio.ajouterUtilisateur(user1)
    biblio.ajouterUtilisateur(user2)


//    biblio.afficherTousLesLivres()


    user1.emprunterLivre(livre1, "01/10/2025")
    user2.emprunterLivre(livre2, "02/10/2025")


    user1.afficherEmprunts()
    user2.afficherEmprunts()


    val emprunt = user1.emprunts.first()
    emprunt.retournerLivre("05/10/2025")

    biblio.afficherTousLesLivres()
}















