package tn.esprit.akremzaied4ssa15.Services.Impls;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tn.esprit.akremzaied4ssa15.Domain.Equipement;
import tn.esprit.akremzaied4ssa15.Exceptions.ResourceNotFoundException;
import tn.esprit.akremzaied4ssa15.Repositories.IEquipementRepository;
import tn.esprit.akremzaied4ssa15.Services.IEquipementService;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class EquipementServiceImpl implements IEquipementService {

    private final IEquipementRepository equipementRepository;

    @Override
    public Equipement add(Equipement equipement) {
        return equipementRepository.save(equipement);
    }

    @Override
    public Equipement update(Equipement equipement) {
        return equipementRepository.save(equipement);
    }

    @Override
    public void delete(Long id) {
        equipementRepository.deleteById(id);
    }

    @Override
    public Equipement getById(Long id) {
        return equipementRepository.findById(id).orElse(null);
    }

    @Override
    public Equipement getEquipementById(Long id) {
        return equipementRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Équipement introuvable avec l'id : {}", id);
                    return new ResourceNotFoundException("Équipement introuvable avec l'id : " + id);
                });
    }

    @Override
    public List<Equipement> getAll() {
        return equipementRepository.findAll();
    }
}
