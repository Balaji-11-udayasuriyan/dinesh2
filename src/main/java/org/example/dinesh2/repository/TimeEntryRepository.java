package org.example.dinesh2.repository;

import org.example.dinesh2.entity.Client;
import org.example.dinesh2.entity.Employee;
import org.example.dinesh2.entity.TimeEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TimeEntryRepository extends JpaRepository<TimeEntry, Long> {

    // ✅ MUST MATCH entity field names exactly
    List<TimeEntry> findByEmployeeAndClient(Employee employee, Client client);
}
