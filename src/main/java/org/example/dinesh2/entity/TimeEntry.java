package org.example.dinesh2.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class TimeEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate workDate;

    private Double hours;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;   // ✅ MUST BE "employee"

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;       // ✅ MUST BE "client"

    public Double getHours() {
        return hours;
    }
}
