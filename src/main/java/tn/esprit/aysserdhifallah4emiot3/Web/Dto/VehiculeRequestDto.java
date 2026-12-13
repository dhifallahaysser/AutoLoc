package tn.esprit.aysserdhifallah4emiot3.Web.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import tn.esprit.aysserdhifallah4emiot3.Domain.CategorieVehicule;

import java.math.BigDecimal;

@Getter
@Setter
public class VehiculeRequestDto {
    @NotBlank(message = "L'immatriculation est obligatoire")
    @Size(min = 9, max = 9, message = "L'immatriculation doit contenir 9 caractères")
    private String immatriculation;
    private String marque;
    private String modele;
    private CategorieVehicule categorie;
    private BigDecimal tarifJournalier;
}
