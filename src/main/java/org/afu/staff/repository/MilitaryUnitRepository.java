package org.afu.staff.repository;
import org.afu.staff.model.MilitaryUnit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MilitaryUnitRepository extends JpaRepository<MilitaryUnit, Long> {
    // Додаткові методи для запитів, якщо потрібно
}