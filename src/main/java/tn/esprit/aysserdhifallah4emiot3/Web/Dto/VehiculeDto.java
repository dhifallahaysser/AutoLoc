package tn.esprit.aysserdhifallah4emiot3.Web.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.aysserdhifallah4emiot3.Domain.CategorieVehicule;
import tn.esprit.aysserdhifallah4emiot3.Domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehiculeDto {
    private Long idVehicule;
    private String immatriculation;
    private String marque;
    private String modele;
    private CategorieVehicule categorie;
    private BigDecimal tarifJournalier;
    private StatutVehicule statut;
    private String nomAgence;
    private Long idAgence;
    private List<Long> idsEquipements;
}
