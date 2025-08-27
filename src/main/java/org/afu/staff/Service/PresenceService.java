package org.afu.staff.Service;

import org.afu.staff.model.Presence;
import org.afu.staff.repository.PresenceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PresenceService {
    private final PresenceRepository presenceRepository;

    @Autowired
    public PresenceService(PresenceRepository presenceRepository) {
        this.presenceRepository = presenceRepository;
    }

    public List<Presence> findAll() {
        return presenceRepository.findAll();
    }

    public Optional<Presence> findById(Long id) {
        return presenceRepository.findById(id);
    }

    public Presence save(Presence presence) {
        return presenceRepository.save(presence);
    }

    public void deleteById(Long id) {
        presenceRepository.deleteById(id);
    }
}