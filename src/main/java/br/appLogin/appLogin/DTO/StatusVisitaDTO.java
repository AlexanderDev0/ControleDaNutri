package br.appLogin.appLogin.DTO;

import jakarta.validation.constraints.NotBlank;

public class StatusVisitaDTO {
    @NotBlank
    private String status;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
