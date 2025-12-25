package org.example.dinesh2.service;

import org.example.dinesh2.entity.Client;
import org.example.dinesh2.entity.Employee;
import org.example.dinesh2.entity.Invoice;
import org.example.dinesh2.entity.TimeEntry;
import org.example.dinesh2.repository.InvoiceRepository;
import org.example.dinesh2.repository.TimeEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class InvoiceService {

    @Autowired
    private TimeEntryRepository timeRepo;

    @Autowired
    private InvoiceRepository invoiceRepo;

    public Invoice generateInvoice(Employee emp, Client client) {

        List<TimeEntry> entries =
                timeRepo.findByEmployeeAndClient(emp, client);

        double totalHours =
                entries.stream().mapToDouble(TimeEntry::getHours).sum();

        double totalAmount = totalHours * emp.getHourlyRate();

        Invoice invoice = new Invoice();
        invoice.setEmployee(emp);
        invoice.setClient(client);
        invoice.setTotalHours(totalHours);
        invoice.setTotalAmount(totalAmount);
        invoice.setInvoiceDate(LocalDate.now());

        return invoiceRepo.save(invoice);
    }
}
