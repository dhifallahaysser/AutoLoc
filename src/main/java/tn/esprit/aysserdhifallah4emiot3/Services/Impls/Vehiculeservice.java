package tn.esprit.aysserdhifallah4emiot3.Services.Impls;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.aysserdhifallah4emiot3.Domain.Agence;
import tn.esprit.aysserdhifallah4emiot3.Domain.Equipement;
import tn.esprit.aysserdhifallah4emiot3.Domain.Vehicule;
import tn.esprit.aysserdhifallah4emiot3.Domain.CategorieVehicule;
import tn.esprit.aysserdhifallah4emiot3.Domain.StatutVehicule;
import tn.esprit.aysserdhifallah4emiot3.Repositories.IAgencerepositories;
import tn.esprit.aysserdhifallah4emiot3.Repositories.IEquipementrepositories;
import tn.esprit.aysserdhifallah4emiot3.Repositories.IVehiculerepositories;
import tn.esprit.aysserdhifallah4emiot3.Services.IVehiculeService;
import tn.esprit.aysserdhifallah4emiot3.Web.Dto.VehiculeDto;
import tn.esprit.aysserdhifallah4emiot3.Web.Dto.VehiculeRequestDto;
import tn.esprit.aysserdhifallah4emiot3.Web.Dto.VehiculeMapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Slf4j
@AllArgsConstructor
@Service
@Transactional
public class Vehiculeservice implements IVehiculeService {
    private final IVehiculerepositories vehiculeRepository;
    private final IAgencerepositories agenceRepository;
    private final IEquipementrepositories equipementRepository;
    private final VehiculeMapper vehiculeMapper;

    @Override
    public Vehicule createVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule getVehiculeById(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "VÃ©hicule introuvable : " + id));
    }

    @Override
    public Vehicule updateVehicule(Vehicule vehicule) {
        if (vehicule.getIdVehicule() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "L'identifiant du vÃ©hicule est obligatoire");
        }
        getVehiculeById(vehicule.getIdVehicule());
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehiculeById(Long id) {
        getVehiculeById(id);
        vehiculeRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> getAllVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule assignVehiculeToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = getVehiculeById(idVehicule);
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Agence introuvable : " + idAgence));
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule assignVehiculeToEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getVehiculeById(idVehicule);
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ã‰quipement introuvable : " + idEquipement));
        if (vehicule.getEquipements().stream().noneMatch(e -> e.getIdEquipement().equals(idEquipement))) {
            vehicule.getEquipements().add(equipement);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignVehiculeFromAgence(Long idVehicule) {
        Vehicule vehicule = getVehiculeById(idVehicule);
        if (vehicule.getAgence() == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Le vÃ©hicule n'est affectÃ© Ã  aucune agence");
        }
        vehicule.setAgence(null);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignVehiculeFromAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = getVehiculeById(idVehicule);
        if (vehicule.getAgence() == null || !vehicule.getAgence().getIdAgence().equals(idAgence)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Le véhicule n'est pas affecté à l'agence " + idAgence);
        }
        vehicule.setAgence(null);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignVehiculeFromEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getVehiculeById(idVehicule);
        boolean removed = vehicule.getEquipements().removeIf(
                equipement -> equipement.getIdEquipement().equals(idEquipement));
        if (!removed) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "L'Ã©quipement " + idEquipement + " n'est pas affectÃ© au vÃ©hicule " + idVehicule);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule addVehiculeAndAssigneTOAgence(Vehicule vehicule, Long idAgence) {
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Agence introuvable : " + idAgence));
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override

    public VehiculeDto toDto(Vehicule vehicule) {
        VehiculeDto dto = new VehiculeDto();
        dto.setIdVehicule(vehicule.getIdVehicule());
        dto.setImmatriculation(vehicule.getImmatriculation());
        dto.setMarque(vehicule.getMarque());
        dto.setModele(vehicule.getModele());
        dto.setCategorie(vehicule.getCategorie());
        dto.setTarifJournalier(vehicule.getTarifJournalier());
        dto.setStatut(vehicule.getStatut());
        dto.setNomAgence(vehicule.getAgence() == null ? null : vehicule.getAgence().getNom());
        dto.setIdAgence(vehicule.getAgence() == null ? null : vehicule.getAgence().getIdAgence());
        dto.setIdsEquipements(vehicule.getEquipements().stream()
                .map(Equipement::getIdEquipement).filter(Objects::nonNull).collect(Collectors.toList()));
        return dto;
    }

    @Override
    public Vehicule createVehicule(VehiculeRequestDto request) {
        Vehicule vehicule = vehiculeMapper.toEntity(request);
        vehicule.setStatut(StatutVehicule.DISPONIBLE);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> getVehiculeByCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> getByCategorieAndTarifJournalier(CategorieVehicule categorie, BigDecimal min, BigDecimal max) {
        if (min != null && max != null) {
            return vehiculeRepository.findByCategorieAndTarifJournalierBetween(categorie, min, max);
        }
        return vehiculeRepository.findByCategorie(categorie).stream()
                .filter(v -> v.getTarifJournalier() != null)
                .filter(v -> min == null || v.getTarifJournalier().compareTo(min) >= 0)
                .filter(v -> max == null || v.getTarifJournalier().compareTo(max) <= 0)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> getByCategorieAndAgenceNom(CategorieVehicule categorie, String nomAgence) {
        return vehiculeRepository.rechercheParCategorieEtNomAgence(categorie, nomAgence);
    }

    @Override
    @Scheduled(cron = "*/15 * * * * *")
    public void alert() {
        log.info("alert");
    }
}
