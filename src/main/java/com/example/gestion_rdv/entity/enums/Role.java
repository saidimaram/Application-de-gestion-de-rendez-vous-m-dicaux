package com.example.gestion_rdv.entity.enums;

public enum Role {
    PATIENT("Patient"),
    MEDECIN("Médecin"),
    ADMIN("Administrateur");

    private String label;

    Role(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}