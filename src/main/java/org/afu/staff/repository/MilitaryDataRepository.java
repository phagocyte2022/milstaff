package org.afu.staff.repository;
import org.afu.staff.model.MilitaryData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MilitaryDataRepository extends JpaRepository<MilitaryData, Long> {
    // Додаткові методи для запитів, якщо потрібно
}