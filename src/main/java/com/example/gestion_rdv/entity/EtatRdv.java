package com.example.gestion_rdv.entity;

public enum EtatRdv {
    EN_ATTENTE("En attente"),
    CONFIRME("Confirmé"),
    ANNULE("Annulé"),
    TERMINE("Terminé");

    private String label;
    EtatRdv(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

}
