package com.klef.fsad.exam;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "invoice_table")
public class Invoice {
    @Id
    @Column(name = "inv_id")
    private int id;

    @Column(name = "inv_name", nullable = false)
    private String name;

    @Column(name = "inv_date", nullable = false)
    private String date;

    @Column(name = "inv_status", nullable = false)
    private String status;

    @Column(name = "inv_amount")
    private double amount;

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Invoice [id=" + id + ", name=" + name + ", date=" + date + ", status=" + status + ", amount=" + amount + "]";
    }
}
