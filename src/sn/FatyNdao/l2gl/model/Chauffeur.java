package sn.FatyNdao.l2gl.model;

import sn.FatyNdao.l2gl.utils.DateUtils;
import sn.FatyNdao.l2gl.utils.Utils;

import java.util.Calendar;
import java.util.Objects;

public class Chauffeur {
    private final int id;
    private String prenom;
    private String nom;
    private Calendar dateNaissance;
    private String permis;
    private String etat;

    public Chauffeur(int id, String prenom, String nom, Calendar dateNaissance, String permis, String etat){
        if(!Utils.Utils(etat)){
            throw new IllegalArgumentException("L'etat est invalide");
        }
        if(permis != "A" && permis != "B") {
            throw new IllegalArgumentException("Le permis est invalide");
        }
        this.etat = etat;
        this.permis = permis;
        this.id = id;
        this.prenom = prenom;
        this.nom = nom;
        this.dateNaissance = dateNaissance;
    }

    public int getId() {
        return id;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Calendar getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(Calendar dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getPermis() {
        return permis;
    }

    public void setPermis(String permis) {
        if(permis != "A" && permis != "B") {
            throw new IllegalArgumentException("Le permis est invalide");
        }
        this.permis= permis;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        if (!Utils.Utils(etat)) {
            throw new IllegalArgumentException("Le vehicule doit etre dispo ou indispo");
        }
        this.etat = etat;
    }

    @Override
    public String toString() {
        return "Chauffeur{" +
                "id=" + id +
                ", prenom='" + prenom + '\'' +
                ", nom='" + nom + '\'' +
                ", dateNaissance=" + dateNaissance.get(Calendar.DAY_OF_MONTH)+"/"+dateNaissance.get(Calendar.MONTH)+"/"+dateNaissance.get(Calendar.YEAR) + '\'' +
                ", permis='" + permis + '\'' +
                ", etat='" + etat + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Chauffeur chauffeur = (Chauffeur) o;
        return getDateNaissance() == chauffeur.getDateNaissance();
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getDateNaissance());
    }
}
