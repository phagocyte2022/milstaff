package org.afu.staff.repository;

import org.afu.staff.model.Presence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PresenceRepository extends JpaRepository<Presence, Long> {
    // Додаткові методи для запитів, якщо потрібно
}