package Devoir01

abstract class Vehicule(
    val immatriculation: String,
    val marque: String,
    val modele: String,
    var kilometrage: Int,
    var disponible: Boolean = true
) {
    open fun afficherDetails() {
        println("Immatriculation: $immatriculation, Marque: $marque, Modèle: $modele, " +
                "Kilométrage: $kilometrage, Disponible: $disponible")
    }

    fun estDisponible(): Boolean = disponible

    fun marquerIndisponible() {
        disponible = false
    }

    fun marquerDisponible() {
        disponible = true
    }

    fun mettreAJourKilometrage(km: Int) {
        kilometrage = km
    }
}

class Voiture(
    immatriculation: String,
    marque: String,
    modele: String,
    kilometrage: Int,
    disponible: Boolean = true,
    val nombrePortes: Int,
    val typeCarburant: String
) : Vehicule(immatriculation, marque, modele, kilometrage, disponible) {
    override fun afficherDetails() {
        println("Nombre de portes: $nombrePortes, Carburant: $typeCarburant")
    }
}

class Moto(
    immatriculation: String,
    marque: String,
    modele: String,
    kilometrage: Int,
    disponible: Boolean = true,
    val cylindree: Int
) : Vehicule(immatriculation, marque, modele, kilometrage, disponible) {

    override fun afficherDetails() {
        println("Cylindrée: ${cylindree} CC")
    }
}


class Conducteur(
    val nom: String,
    val prenom: String,
    val numeroPermis: String
) {
    fun afficherDetails() {
        println("Conducteur: $prenom $nom, Permis: $numeroPermis")
    }
}


class Reservation(
    val vehicule: Vehicule,
    val conducteur: Conducteur,
    val dateDebut: String,
    val dateFin: String,
    val kilometrageDebut: Int,
    var kilometrageFin: Int? = null
) {
    fun cloturerReservation(kilometrageRetour: Int) {
        kilometrageFin = kilometrageRetour
        vehicule.mettreAJourKilometrage(kilometrageRetour)
        vehicule.marquerDisponible()
        println("Réservation clôturée pour véhicule ${vehicule.immatriculation}. Kilométrage final: $kilometrageRetour")
    }

    fun afficherDetails() {
        println("Réservation-Véhicule:${vehicule.immatriculation},Conducteur:${conducteur.nom}${conducteur.prenom},"+
                "Du $dateDebut au $dateFin,"+
                "Km début:$kilometrageDebut,Km fin:${kilometrageFin ?:"En cours"}")

    }
}



class VehiculeIndisponibleException(message: String) : Exception(message)
class VehiculeNonTrouveException(message: String) : Exception(message)


class ParcAutomobile {
    val vehicules: MutableList<Vehicule> = mutableListOf()
    val reservations: MutableList<Reservation> = mutableListOf()

    fun ajouterVehicule(vehicule: Vehicule) {
        vehicules.add(vehicule)
    }

    fun supprimerVehicule(immatriculation: String) {
        val vehicule = vehicules.find { it.immatriculation == immatriculation }
        if (vehicule != null) {
            vehicules.remove(vehicule)
            println("Véhicule $immatriculation supprimé.")
        } else {
            throw VehiculeNonTrouveException("Le véhicule $immatriculation n'existe pas dans le parc.")
        }
    }

    fun reserverVehicule(
        immatriculation: String,
        conducteur: Conducteur,
        dateDebut: String,
        dateFin: String
    ) {
        val vehicule = vehicules.find { it.immatriculation == immatriculation }
            ?: throw VehiculeNonTrouveException("Véhicule $immatriculation introuvable.")

        if (!vehicule.estDisponible()) {
            throw VehiculeIndisponibleException("Le véhicule $immatriculation n'est pas disponible.")
        }

        vehicule.marquerIndisponible()
        val reservation = Reservation(vehicule, conducteur, dateDebut, dateFin, vehicule.kilometrage)
        reservations.add(reservation)
        println("Réservation effectuée pour le véhicule $immatriculation par ${conducteur.prenom} ${conducteur.nom}.")
    }

    fun afficherVehiculesDisponibles() {
        println("Véhicules disponibles :")
        vehicules.filter { it.estDisponible() }.forEach { it.afficherDetails() }
    }

    fun afficherReservations() {
        println("Liste des réservations :")
        reservations.forEach { it.afficherDetails() }
    }
}


fun main() {
    val parc = ParcAutomobile()

    val voiture1 = Voiture("AA-123-BB", "Peugeot", "208", 15000, true, 5, "Essence")
    val voiture2 = Voiture("CC-456-DD", "Renault", "Clio", 30000, true, 3, "Diesel")
    val moto1 = Moto("EE-789-FF", "Yamaha", "MT-07", 12000, true, 689)

    parc.ajouterVehicule(voiture1)
    parc.ajouterVehicule(voiture2)
    parc.ajouterVehicule(moto1)

    val conducteur1 = Conducteur("Dupont", "Jean", "PERMIS123")
    val conducteur2 = Conducteur("Martin", "Lucie", "PERMIS456")

    parc.reserverVehicule("AA-123-BB", conducteur1, "01/10/2025", "05/10/2025")
    parc.reserverVehicule("EE-789-FF", conducteur2, "02/10/2025", "04/10/2025")

    parc.afficherReservations()

    val reservation = parc.reservations.first()
    reservation.cloturerReservation(15500)

    parc.afficherVehiculesDisponibles()
}
