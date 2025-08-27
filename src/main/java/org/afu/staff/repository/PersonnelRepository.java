package org.afu.staff.repository;
import org.afu.staff.model.Personnel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonnelRepository extends JpaRepository<Personnel, Long> {
    // Додаткові методи для запитів, якщо потрібно
}