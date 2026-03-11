package com.rex.boilerplate.springboot.service;

import com.rex.boilerplate.springboot.model.Invoice;
import java.util.List;

public interface InvoiceService {
    List<Invoice> getAllInvoices();
}
