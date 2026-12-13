package tn.esprit.aysserdhifallah4emiot3.Services;

import tn.esprit.aysserdhifallah4emiot3.Domain.Vehicule;
import tn.esprit.aysserdhifallah4emiot3.Web.Dto.VehiculeDto;
import tn.esprit.aysserdhifallah4emiot3.Web.Dto.VehiculeRequestDto;
import tn.esprit.aysserdhifallah4emiot3.Domain.CategorieVehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    Vehicule createVehicule(Vehicule vehicule);
    Vehicule getVehiculeById(Long id);
    Vehicule updateVehicule(Vehicule vehicule);
    void deleteVehiculeById(Long id);
    List<Vehicule> getAllVehicules();
    Vehicule assignVehiculeToAgence(Long idVehicule, Long idAgence);
    Vehicule assignVehiculeToEquipement(Long idVehicule, Long idEquipement);
    Vehicule unassignVehiculeFromAgence(Long idVehicule);
    Vehicule unassignVehiculeFromAgence(Long idVehicule, Long idAgence);
    Vehicule unassignVehiculeFromEquipement(Long idVehicule, Long idEquipement);
    Vehicule addVehiculeAndAssigneTOAgence(Vehicule vehicule, Long idAgence);
    VehiculeDto toDto(Vehicule vehicule);
    Vehicule createVehicule(VehiculeRequestDto request);
    List<Vehicule> getVehiculeByCategorie(CategorieVehicule categorie);
    List<Vehicule> getByCategorieAndTarifJournalier(CategorieVehicule categorie, BigDecimal min, BigDecimal max);
    List<Vehicule> getByCategorieAndAgenceNom(CategorieVehicule categorie, String nomAgence);
    void alert();
}
