package com.rex.boilerplate.springboot.service;

import com.rex.boilerplate.springboot.model.Invoice;
import com.rex.boilerplate.springboot.repository.InvoiceRepository;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository invoiceRepository;

    @Override
    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }
}
