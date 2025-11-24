package com.example.gestion_rdv.entity.enums;

public enum EtatRdv {
    EN_ATTENTE("En attente de confirmation"),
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