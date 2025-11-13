package com.example.gestion_rdv.entity.enums;

public enum TypeNotification {
    RAPPEL("Rappel de rendez-vous"),
    CONFIRMATION("Confirmation de rendez-vous"),
    ANNULATION("Annulation de rendez-vous"),
    MODIFICATION("Modification de rendez-vous"),
    NOUVEAU_RDV("Nouveau rendez-vous");

    private String label;

    TypeNotification(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}