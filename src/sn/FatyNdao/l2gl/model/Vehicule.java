package sn.FatyNdao.l2gl.model;

import sn.FatyNdao.l2gl.utils.DateUtils;
import sn.FatyNdao.l2gl.utils.Utils;

import java.util.Calendar;
import java.util.Objects;

public class Vehicule {

    private final String immatriculation;
    private String marque;
    private String type;
    private String etat;
    private Calendar datefabrication;

    public Vehicule(String immatriculation, String marque, String type, String etat, Calendar datefabrication){
        if (type != "lourd" && type != "leger"){
           throw new IllegalArgumentException("Le vehicule doit etre de type lourd ou leger");
        }
        if (!Utils.Utils(etat)) {
           throw new IllegalArgumentException("Le vehicule doit etre dispo ou indispo");
        }
        this.type = type;
        this.etat = etat;
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.datefabrication = datefabrication;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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

    public Calendar getDatefabrication() {
        return datefabrication;
    }

    public void setDatefabrication(Calendar datefabrication) {
        this.datefabrication = datefabrication;
    }

    @Override
    public String toString() {
        return "Vehicule{" +
                "immatriculation='" + immatriculation + '\'' +
                ", marque='" + marque + '\'' +
                ", type='" + type + '\'' +
                ", etat='" + etat + '\'' +
                ", datefabrication=" + datefabrication.get(Calendar.DAY_OF_MONTH)+"/"+datefabrication.get(Calendar.MONTH)+"/"+datefabrication.get(Calendar.YEAR) + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Vehicule vehicule = (Vehicule) o;
        return Objects.equals(getType(), vehicule.getType());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getType());
    }
}
