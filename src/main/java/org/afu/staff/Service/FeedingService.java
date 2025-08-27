package org.afu.staff.Service;

import org.afu.staff.model.Feeding;
import org.afu.staff.repository.FeedingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FeedingService {
    private final FeedingRepository feedingRepository;

    @Autowired
    public FeedingService(FeedingRepository feedingRepository) {
        this.feedingRepository = feedingRepository;
    }

    public List<Feeding> findAll() {
        return feedingRepository.findAll();
    }

    public Optional<Feeding> findById(Long id) {
        return feedingRepository.findById(id);
    }

    public Feeding save(Feeding feeding) {
        return feedingRepository.save(feeding);
    }

    public void deleteById(Long id) {
        feedingRepository.deleteById(id);
    }
}