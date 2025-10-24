package com.sayf.model;

import java.io.Serializable;

public class Voiture  implements Serializable {
    private String marque;
    private String model;
    private int annee;
    private double carburant;

    public Voiture(String marque, String model, int annee, double carburant) {
        this.marque = marque;
        this.model = model;
        this.annee = annee;
        this.carburant = carburant;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public int getAnnee() {
        return annee;
    }

    public void setAnnee(int annee) {
        this.annee = annee;
    }

    public double getCarburant() {
        return carburant;
    }

    public void setCarburant(double carburant) {
        this.carburant = carburant;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    @Override
    public String toString() {
        return "Voiture [marque=" + marque + ", model=" + model + ", annee=" + annee + ", carburant=" + carburant +"]";
    }
}
