package tn.esprit.aysserdhifallah4emiot3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.aysserdhifallah4emiot3.Domain.Vehicule;
import tn.esprit.aysserdhifallah4emiot3.Domain.CategorieVehicule;
import tn.esprit.aysserdhifallah4emiot3.Services.IVehiculeService;
import tn.esprit.aysserdhifallah4emiot3.Web.Dto.VehiculeDto;
import tn.esprit.aysserdhifallah4emiot3.Web.Dto.VehiculeRequestDto;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;
@Tag(name = "Vehicule", description = "Gestion vehicule")
@RequiredArgsConstructor
@RestController
@RequestMapping("/vehicule")
public class VehiculeRestController {
    private final IVehiculeService vehiculeservice;
    @Operation(summary = "Create a new vehicule")
    @PostMapping
    public VehiculeDto createVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeservice.toDto(vehiculeservice.createVehicule(vehicule));
    }
    @GetMapping("/{id}")
    public VehiculeDto getVehiculeById(@PathVariable long id) {
        return vehiculeservice.toDto(vehiculeservice.getVehiculeById(id));
    }
   @PutMapping
    public VehiculeDto updateVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeservice.toDto(vehiculeservice.updateVehicule(vehicule));
    }
    @DeleteMapping("/{id}")
    public void deleteVehiculeById(@PathVariable long id) {
        vehiculeservice.deleteVehiculeById(id);
    }
    @GetMapping
    public List<VehiculeDto> getAllVehicules() {
        return vehiculeservice.getAllVehicules().stream()
                .map(vehiculeservice::toDto)
                .collect(Collectors.toList());
    }
    @PutMapping("/{idVehicule}/agence/{idAgence}")
    public VehiculeDto assignVehiculeToAgence(@PathVariable long idVehicule, @PathVariable Long idAgence) {
        return vehiculeservice.toDto(vehiculeservice.assignVehiculeToAgence(idVehicule, idAgence));
    }
    @PutMapping("/{idVehicule}/equipement/{idEquipement}")
    public VehiculeDto assignVehiculeToEquipement(
            @PathVariable("idVehicule") long idVehicule,
            @PathVariable("idEquipement") long idEquipement) {

        return vehiculeservice.toDto(vehiculeservice.assignVehiculeToEquipement(
                idVehicule, idEquipement));
    }
    @DeleteMapping("/{idVehicule}/agence")
    public VehiculeDto unassignVehiculeFromAgence(@PathVariable Long idVehicule) {
        return vehiculeservice.toDto(vehiculeservice.unassignVehiculeFromAgence(idVehicule));
    }

    @PutMapping("/{idVehicule}/unassign/agence/{idAgence}")
    public VehiculeDto unassignVehiculeFromAgence(
            @PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeservice.toDto(
                vehiculeservice.unassignVehiculeFromAgence(idVehicule, idAgence));
    }

    @DeleteMapping("/{idVehicule}/equipement/{idEquipement}")
    public VehiculeDto unassignVehiculeFromEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {
        return vehiculeservice.toDto(
                vehiculeservice.unassignVehiculeFromEquipement(idVehicule, idEquipement));
    }

    @PutMapping("/{idVehicule}/unassign/equipement/{idEquipement}")
    public VehiculeDto unassignVehiculeFromEquipementWithPut(
            @PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeservice.toDto(
                vehiculeservice.unassignVehiculeFromEquipement(idVehicule, idEquipement));
    }

    @PutMapping("/{idVehicule}/assign/agence/{idAgence}")
    public VehiculeDto assignVehiculeToAgenceWithAssignPath(
            @PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeservice.toDto(
                vehiculeservice.assignVehiculeToAgence(idVehicule, idAgence));
    }

    @PutMapping("/{idVehicule}/assign/equipement/{idEquipement}")
    public VehiculeDto assignVehiculeToEquipementWithAssignPath(
            @PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeservice.toDto(
                vehiculeservice.assignVehiculeToEquipement(idVehicule, idEquipement));
    }

    @Operation(summary = "afficher un vehiculeDTO selon id")
    @PostMapping("/{idAgence}")
    public VehiculeDto addVehiculeAndAssigneTOAgence(@RequestBody Vehicule vehicule,@PathVariable("idAgence") Long idAgence) {
        return vehiculeservice.toDto(vehiculeservice.addVehiculeAndAssigneTOAgence(vehicule, idAgence));
    }

    @PostMapping("/addvehicule_and_assign/{idAgence}")
    public VehiculeDto addVehiculeAndAssign(
            @RequestBody Vehicule vehicule, @PathVariable Long idAgence) {
        return vehiculeservice.toDto(
                vehiculeservice.addVehiculeAndAssigneTOAgence(vehicule, idAgence));
    }

    @PostMapping("/addvehicule_equipement_and_assign/{idAgence}")
    public VehiculeDto addVehiculeAndEquipementAssign(
            @RequestBody Vehicule vehicule, @PathVariable Long idAgence) {
        return vehiculeservice.toDto(
                vehiculeservice.addVehiculeAndAssigneTOAgence(vehicule, idAgence));
    }

    @PostMapping("/dto")
    public VehiculeDto createVehicule(@Valid @RequestBody VehiculeRequestDto request) {
        return vehiculeservice.toDto(vehiculeservice.createVehicule(request));
    }

    @GetMapping("/dto/{id}")
    public VehiculeDto getVehiculeDtoById(@PathVariable Long id) {
        return vehiculeservice.toDto(vehiculeservice.getVehiculeById(id));
    }

    @Operation(summary = "afficher la des vehicules selon categorie")
    @GetMapping("/categorie/{categorie}")
    public List<VehiculeDto> getVehiculeByCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeservice.getVehiculeByCategorie(categorie).stream().map(vehiculeservice::toDto).toList();
    }
    @Operation(summary = "afficher la liste des vehicules selon categorie et tarif")
    @GetMapping("/categorie-tarif/{categorie}")
    public List<VehiculeDto> getByCategorieAndTarifJournalier(
            @PathVariable CategorieVehicule categorie,
            @RequestParam(required = false) BigDecimal min,
            @RequestParam(required = false) BigDecimal max) {
        return vehiculeservice.getByCategorieAndTarifJournalier(categorie, min, max)
                .stream().map(vehiculeservice::toDto).toList();
    }

    @GetMapping("/categorie-agence/{categorie}")
    public List<VehiculeDto> getByCategorieAndAgenceNom(
            @PathVariable CategorieVehicule categorie, @RequestParam String nomAgence) {
        return vehiculeservice.getByCategorieAndAgenceNom(categorie, nomAgence)
                .stream().map(vehiculeservice::toDto).toList();
    }

    @GetMapping("/categorie_Tarif/{categorie}")
    public List<VehiculeDto> getByCategorieAndTarifJournalierLegacy(
            @PathVariable CategorieVehicule categorie,
            @RequestParam(required = false) BigDecimal min,
            @RequestParam(required = false) BigDecimal max) {
        return getByCategorieAndTarifJournalier(categorie, min, max);
    }

    @GetMapping("/categorie_Agence_Nom/{categorie}")
    public List<VehiculeDto> getByCategorieAndAgenceNomLegacy(
            @PathVariable CategorieVehicule categorie, @RequestParam String nomAgence) {
        return getByCategorieAndAgenceNom(categorie, nomAgence);
    }

    @GetMapping("/recherche_categorie_Agence_Nom/{categorie}")
    public List<VehiculeDto> searchByCategorieAndAgenceNom(
            @PathVariable CategorieVehicule categorie, @RequestParam String nomAgence) {
        return getByCategorieAndAgenceNom(categorie, nomAgence);
    }
}
