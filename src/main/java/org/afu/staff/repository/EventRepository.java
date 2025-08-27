package org.afu.staff.repository;

import org.afu.staff.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    // Додаткові методи для запитів, якщо потрібно
}