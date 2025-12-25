package org.example.dinesh2.controller;

import org.example.dinesh2.entity.Client;
import org.example.dinesh2.entity.Employee;
import org.example.dinesh2.entity.TimeEntry;
import org.example.dinesh2.repository.ClientRepository;
import org.example.dinesh2.repository.EmployeeRepository;
import org.example.dinesh2.repository.TimeEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/time-entries")
public class TimeEntryController {

    @Autowired
    private TimeEntryRepository timeEntryRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ClientRepository clientRepository;

    // ✅ Get all time entries
    @GetMapping
    public List<TimeEntry> getAllTimeEntries() {
        return timeEntryRepository.findAll();
    }

    // ✅ Add time entry
    @PostMapping
    public TimeEntry addTimeEntry(@RequestBody org.example.dinesh2.dto.TimeEntryRequest request) {

        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        Client client = clientRepository.findById(request.getClientId())
                .orElseThrow(() -> new RuntimeException("Client not found"));

        TimeEntry entry = new TimeEntry();
        entry.setEmployee(employee);
        entry.setClient(client);
        entry.setHours(request.getHours());
        entry.setWorkDate(request.getWorkDate());

        return timeEntryRepository.save(entry);
    }
}
