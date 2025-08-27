package org.afu.staff.repository;

import org.afu.staff.model.Feeding;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FeedingRepository extends JpaRepository<Feeding, Long> {
    // Додаткові методи для запитів, якщо потрібно
}