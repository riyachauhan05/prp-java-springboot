package com.example.demo.model;

import com.arangodb.springframework.annotation.Document;
import org.springframework.data.annotation.Id;

import java.util.Date;
import java.util.List;

@Document("transactions") // Tells ArangoDB to map this class to the transactions collection.
public class Transaction {

    @Id // id field as the primary key
    private String id;

    private String type;
    private Double amount;
    private String account;
    private String category;
    private Date date;
    private String notes;
    private List<String> tags;

    public Transaction() {
    } // Default constructor required by Spring and ArangoDB to instantiate the object
      // during deserialization.

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

}
