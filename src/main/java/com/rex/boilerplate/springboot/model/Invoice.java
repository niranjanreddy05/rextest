package com.rex.boilerplate.springboot.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "invoices", schema = "invoice")
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rex_invoice_id")
    private Long id;

    @Column(name = "document_number", nullable = false)
    private String documentNumber;

    @Column(name = "document_link")
    private String documentLink;

    @Column(name = "document_type", nullable = false)
    private String documentType;

    @Column(name = "document_name", nullable = false)
    private String documentName;

    @Column(name = "accounting_text", nullable = false)
    private String accountingText;

    @Column(name = "vendor")
    private String vendor;

    @Column(name = "vendor_number")
    private String vendorNumber;

    @Column(name = "vendor_invoice_number")
    private String vendorInvoiceNumber;

    @Column(name = "currency")
    private String currency;

    @Column(name = "invoicetotal_gross")
    private BigDecimal invoiceTotalGross;

    @Column(name = "invoicetotal_net")
    private BigDecimal invoiceTotalNet;

    @Column(name = "invoicetotal_vat")
    private BigDecimal invoiceTotalVat;

    @Column(name = "supply_date")
    private LocalDate supplyDate;

    @Column(name = "payment_date")
    private LocalDate paymentDate;

    @Column(name = "released_at")
    private OffsetDateTime releasedAt;

    @Column(name = "created_at", updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;

    @Column(name = "payrolltaxtion_required")
    private Boolean payrollTaxationRequired;

    /*
     * =========================
     * RELATIONS
     * =========================
     */

    // Many invoices can belong to one user
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recipient")
    private RexUser recipient;

    /*
     * =========================
     * CUSTOM FIELDS
     * =========================
     */

    private String customfield1;
    private String customfield2;
    private String customfield3;
    private String customfield4;
    private String customfield5;
    private String customfield6;
    private String customfield7;
    private String customfield8;
    private String customfield9;
    private String customfield10;
    private String customfield11;
    private String customfield12;
    private String customfield13;
    private String customfield14;

    /*
     * =========================
     * GETTERS AND SETTERS
     * =========================
     */

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDocumentNumber() {
        return documentNumber;
    }

    public void setDocumentNumber(String documentNumber) {
        this.documentNumber = documentNumber;
    }

    public String getDocumentLink() {
        return documentLink;
    }

    public void setDocumentLink(String documentLink) {
        this.documentLink = documentLink;
    }

    public String getDocumentType() {
        return documentType;
    }

    public void setDocumentType(String documentType) {
        this.documentType = documentType;
    }

    public String getDocumentName() {
        return documentName;
    }

    public void setDocumentName(String documentName) {
        this.documentName = documentName;
    }

    public String getAccountingText() {
        return accountingText;
    }

    public void setAccountingText(String accountingText) {
        this.accountingText = accountingText;
    }

    public String getVendor() {
        return vendor;
    }

    public void setVendor(String vendor) {
        this.vendor = vendor;
    }

    public String getVendorNumber() {
        return vendorNumber;
    }

    public void setVendorNumber(String vendorNumber) {
        this.vendorNumber = vendorNumber;
    }

    public String getVendorInvoiceNumber() {
        return vendorInvoiceNumber;
    }

    public void setVendorInvoiceNumber(String vendorInvoiceNumber) {
        this.vendorInvoiceNumber = vendorInvoiceNumber;
    }

    public BigDecimal getInvoiceTotalGross() {
        return invoiceTotalGross;
    }

    public void setInvoiceTotalGross(BigDecimal invoiceTotalGross) {
        this.invoiceTotalGross = invoiceTotalGross;
    }

    public BigDecimal getInvoiceTotalNet() {
        return invoiceTotalNet;
    }

    public void setInvoiceTotalNet(BigDecimal invoiceTotalNet) {
        this.invoiceTotalNet = invoiceTotalNet;
    }

    public BigDecimal getInvoiceTotalVat() {
        return invoiceTotalVat;
    }

    public void setInvoiceTotalVat(BigDecimal invoiceTotalVat) {
        this.invoiceTotalVat = invoiceTotalVat;
    }

    public LocalDate getSupplyDate() {
        return supplyDate;
    }

    public void setSupplyDate(LocalDate supplyDate) {
        this.supplyDate = supplyDate;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public OffsetDateTime getReleasedAt() {
        return releasedAt;
    }

    public void setReleasedAt(OffsetDateTime releasedAt) {
        this.releasedAt = releasedAt;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Boolean getPayrollTaxationRequired() {
        return payrollTaxationRequired;
    }

    public void setPayrollTaxationRequired(Boolean payrollTaxationRequired) {
        this.payrollTaxationRequired = payrollTaxationRequired;
    }

    public RexUser getRecipient() {
        return recipient;
    }

    public void setRecipient(RexUser recipient) {
        this.recipient = recipient;
    }

    public String getCustomfield1() { return customfield1; }
    public void setCustomfield1(String customfield1) { this.customfield1 = customfield1; }

    public String getCustomfield2() { return customfield2; }
    public void setCustomfield2(String customfield2) { this.customfield2 = customfield2; }

    public String getCustomfield3() { return customfield3; }
    public void setCustomfield3(String customfield3) { this.customfield3 = customfield3; }

    public String getCustomfield4() { return customfield4; }
    public void setCustomfield4(String customfield4) { this.customfield4 = customfield4; }

    public String getCustomfield5() { return customfield5; }
    public void setCustomfield5(String customfield5) { this.customfield5 = customfield5; }

    public String getCustomfield6() { return customfield6; }
    public void setCustomfield6(String customfield6) { this.customfield6 = customfield6; }

    public String getCustomfield7() { return customfield7; }
    public void setCustomfield7(String customfield7) { this.customfield7 = customfield7; }

    public String getCustomfield8() { return customfield8; }
    public void setCustomfield8(String customfield8) { this.customfield8 = customfield8; }

    public String getCustomfield9() { return customfield9; }
    public void setCustomfield9(String customfield9) { this.customfield9 = customfield9; }

    public String getCustomfield10() { return customfield10; }
    public void setCustomfield10(String customfield10) { this.customfield10 = customfield10; }

    public String getCustomfield11() { return customfield11; }
    public void setCustomfield11(String customfield11) { this.customfield11 = customfield11; }

    public String getCustomfield12() { return customfield12; }
    public void setCustomfield12(String customfield12) { this.customfield12 = customfield12; }

    public String getCustomfield13() { return customfield13; }
    public void setCustomfield13(String customfield13) { this.customfield13 = customfield13; }

    public String getCustomfield14() { return customfield14; }
    public void setCustomfield14(String customfield14) { this.customfield14 = customfield14; }
}
