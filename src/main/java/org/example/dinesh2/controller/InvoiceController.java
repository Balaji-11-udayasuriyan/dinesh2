package org.example.dinesh2.controller;

import org.example.dinesh2.entity.Client;
import org.example.dinesh2.entity.Employee;
import org.example.dinesh2.entity.Invoice;
import org.example.dinesh2.entity.TimeEntry;
import org.example.dinesh2.repository.ClientRepository;
import org.example.dinesh2.repository.EmployeeRepository;
import org.example.dinesh2.repository.InvoiceRepository;
import org.example.dinesh2.repository.TimeEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/invoices")
public class InvoiceController {

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Autowired
    private TimeEntryRepository timeEntryRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ClientRepository clientRepository;

    // ✅ Get all invoices
    @GetMapping
    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }

    // ✅ Generate invoice
    @PostMapping("/generate")
    public Invoice generateInvoice(
            @RequestParam Long employeeId,
            @RequestParam Long clientId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        List<TimeEntry> entries =
                timeEntryRepository.findByEmployeeAndClient(employee, client);

        double totalHours = entries.stream()
                .mapToDouble(TimeEntry::getHours)
                .sum();

        double totalAmount = totalHours * employee.getHourlyRate();

        Invoice invoice = new Invoice();
        invoice.setEmployee(employee);
        invoice.setClient(client);
        invoice.setTotalHours(totalHours);
        invoice.setTotalAmount(totalAmount);
        invoice.setInvoiceDate(LocalDate.now());

        return invoiceRepository.save(invoice);
    }
}
