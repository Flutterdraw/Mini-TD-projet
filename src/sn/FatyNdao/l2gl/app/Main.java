package sn.FatyNdao.l2gl.app;

import sn.FatyNdao.l2gl.Interfaces.*;
import sn.FatyNdao.l2gl.model.Chauffeur;
import sn.FatyNdao.l2gl.model.Vehicule;

import java.util.Calendar;

public class Main {
    public static void main(String args[]) {
        Calendar annee = Calendar.getInstance();
        annee.set(Calendar.YEAR, 2000);
        annee.set(Calendar.MONTH, 8);
        annee.set(Calendar.DAY_OF_MONTH, 5);

        Calendar annee2 = Calendar.getInstance();
        annee2.set(Calendar.YEAR, 1999);
        annee2.set(Calendar.MONTH, 2);
        annee2.set(Calendar.DAY_OF_MONTH, 31);

        Calendar date = Calendar.getInstance();
        date.set(Calendar.YEAR, 1985);
        date.set(Calendar.MONTH, 2);
        date.set(Calendar.DAY_OF_MONTH, 7);

        Chauffeur c = new Chauffeur(1, "Abou", "Samb", date, "A", "indispo");
        Vehicule v = new Vehicule("A001", "Toyota", "leger", "dispo", annee);
        Vehicule v2 = new Vehicule("A002", "Mercedes", "lourd", "indispo", annee2);

        conformite conformite = (v0, c0) -> {
            if (v0.getType().equals("leger") || c0.getPermis().equals("A")) {
                return true;
            }
            return false;
        };

        conformiteV disponibiliteV = (v0) -> {
            if (v0.getEtat().equals("dispo")) {
                return true;
            }
            return false;
        };

        conformiteV Amortissement = (v0) -> {
            Calendar today = Calendar.getInstance();
            Calendar datef = v0.getDatefabrication();
            if (today.get(Calendar.YEAR) - datef.get(Calendar.YEAR) > 5) {
                return true;
            }
            return false;
        };

        conformiteC dispoC = (c0) -> {
            if (c0.getEtat().equals("dispo")) {
                return true;
            }
            return false;
        };

         Compare<Vehicule> compareV = ( v0, v01) -> {
            return v0.getType().compareTo(v01.getType());
         };

         Compare<Chauffeur> compareC = (c0, c01) -> {
             Calendar datef = c0.getDateNaissance();
             Calendar datef2 = c01.getDateNaissance();
             return datef.compareTo(datef2);
         };

        conformiteC retraite = (c0) -> {
            Calendar today = Calendar.getInstance();
            Calendar datef = c0.getDateNaissance();
            if (today.get(Calendar.YEAR) - datef.get(Calendar.YEAR) >= 60) {
                return true;
            }
            return false;
        };

        Chaine<Chauffeur> stringC = (c0) -> {
            return c0.toString();
        };
    }
}
