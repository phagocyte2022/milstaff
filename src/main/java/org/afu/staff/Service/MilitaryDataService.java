package org.afu.staff.Service;

import org.afu.staff.model.MilitaryData;
import org.afu.staff.repository.MilitaryDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MilitaryDataService {
    private final MilitaryDataRepository militaryDataRepository;

    @Autowired
    public MilitaryDataService(MilitaryDataRepository militaryDataRepository) {
        this.militaryDataRepository = militaryDataRepository;
    }

    public List<MilitaryData> findAll() {
        return militaryDataRepository.findAll();
    }

    public Optional<MilitaryData> findById(Long id) {
        return militaryDataRepository.findById(id);
    }

    public MilitaryData save(MilitaryData militaryData) {
        return militaryDataRepository.save(militaryData);
    }

    public void deleteById(Long id) {
        militaryDataRepository.deleteById(id);
    }
}