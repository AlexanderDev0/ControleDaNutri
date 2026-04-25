package br.appLogin.appLogin.service;

public enum StatusVisita {
    AGENDADAS("Agendadas"),
    CANCELADAS("Canceladas"),
    REALIZADAS("Realizadas");

    private final String label;

    StatusVisita(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public static String normalize(String value) {
        for (StatusVisita status : values()) {
            if (status.label.equalsIgnoreCase(value)) {
                return status.label;
            }
        }

        throw new IllegalArgumentException("Status de visita invalido");
    }
}
