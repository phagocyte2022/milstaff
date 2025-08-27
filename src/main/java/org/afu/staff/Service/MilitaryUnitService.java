package org.afu.staff.Service;

import org.afu.staff.model.MilitaryUnit;
import org.afu.staff.repository.MilitaryUnitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MilitaryUnitService {
    private final MilitaryUnitRepository militaryUnitRepository;

    @Autowired
    public MilitaryUnitService(MilitaryUnitRepository militaryUnitRepository) {
        this.militaryUnitRepository = militaryUnitRepository;
    }

    public List<MilitaryUnit> findAll() {
        return militaryUnitRepository.findAll();
    }

    public Optional<MilitaryUnit> findById(Long id) {
        return militaryUnitRepository.findById(id);
    }

    public MilitaryUnit save(MilitaryUnit militaryUnit) {
        return militaryUnitRepository.save(militaryUnit);
    }

    public void deleteById(Long id) {
        militaryUnitRepository.deleteById(id);
    }
}