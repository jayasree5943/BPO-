package com.model;

import java.sql.Timestamp;

public class InvoiceDetailsModel {

    // ===== PRIMARY / LINK =====
    private int verifyId;
    private int imageId;

    // ===== HEADER (VC + QC) =====
    private String vendorName;
    private String invoiceNumber;
    private String invoiceDate;
    private String poNumber;
    private double invoiceTotal;

    // ===== ITEM DETAILS =====
    private String itemNo;
    private String itemName;
    private double price;
    private int quantity;
    private double cgst;
    private double sgst;
    private double itemTotal;
    private double subTotal;

    // ===== VC AUDIT =====
    private String verifiedBy;
    private Timestamp verifiedTime;

    // ===== QC AUDIT =====
    private String qcCheckedBy;
    private Timestamp qcCheckedTime;

    // ================= GETTERS & SETTERS =================

    public int getVerifyId() {
        return verifyId;
    }

    public void setVerifyId(int verifyId) {
        this.verifyId = verifyId;
    }

    public int getImageId() {
        return imageId;
    }

    public void setImageId(int imageId) {
        this.imageId = imageId;
    }

    public String getVendorName() {
        return vendorName;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public String getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(String invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public String getPoNumber() {
        return poNumber;
    }

    public void setPoNumber(String poNumber) {
        this.poNumber = poNumber;
    }

    public double getInvoiceTotal() {
        return invoiceTotal;
    }

    public void setInvoiceTotal(double invoiceTotal) {
        this.invoiceTotal = invoiceTotal;
    }

    public String getItemNo() {
        return itemNo;
    }

    public void setItemNo(String itemNo) {
        this.itemNo = itemNo;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getCgst() {
        return cgst;
    }

    public void setCgst(double cgst) {
        this.cgst = cgst;
    }

    public double getSgst() {
        return sgst;
    }

    public void setSgst(double sgst) {
        this.sgst = sgst;
    }

    public double getItemTotal() {
        return itemTotal;
    }

    public void setItemTotal(double itemTotal) {
        this.itemTotal = itemTotal;
    }

    public double getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(double subTotal) {
        this.subTotal = subTotal;
    }

    public String getVerifiedBy() {
        return verifiedBy;
    }

    public void setVerifiedBy(String verifiedBy) {
        this.verifiedBy = verifiedBy;
    }

    public Timestamp getVerifiedTime() {
        return verifiedTime;
    }

    public void setVerifiedTime(Timestamp verifiedTime) {
        this.verifiedTime = verifiedTime;
    }

    public String getQcCheckedBy() {
        return qcCheckedBy;
    }

    public void setQcCheckedBy(String qcCheckedBy) {
        this.qcCheckedBy = qcCheckedBy;
    }

    public Timestamp getQcCheckedTime() {
        return qcCheckedTime;
    }

    public void setQcCheckedTime(Timestamp qcCheckedTime) {
        this.qcCheckedTime = qcCheckedTime;
    }
}
