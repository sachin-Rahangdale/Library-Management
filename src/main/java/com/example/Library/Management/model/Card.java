package com.example.Library.Management.model;

import com.example.Library.Management.Enums.Status;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity// we will use Document on mongo
@Table(name="card")
public class Card {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)// to generate id
    private int cardId;

    @CreationTimestamp//auto date and time assign during object creation
    private Date issueDate;

    @UpdateTimestamp
    private Date updateDate;

    private Date expiryDate;

    @Enumerated(EnumType.STRING)
    private Status cardStatus;

    @OneToOne//relationship
    @JoinColumn
    @JsonIgnore
    Student student;

    @OneToMany(mappedBy = "card")
    @JsonManagedReference
    private List<Transaction> issuedBook = new ArrayList<>();

    public List<Transaction> getIssuedBook() {
        return issuedBook;
    }

    public void setIssuedBook(List<Transaction> issuedBook) {
        this.issuedBook = issuedBook;
    }

    public Card() {
    }

    public Card(int cardId, Date issueDate, Date updateDate, Date expiryDate, Status cardStatus, Student student) {
        this.cardId = cardId;
        this.issueDate = issueDate;
        this.updateDate = updateDate;
        this.expiryDate = expiryDate;
        this.cardStatus = cardStatus;
        this.student = student;
    }

    public int getCardId() {
        return cardId;
    }

    public void setCardId(int cardId) {
        this.cardId = cardId;
    }

    public Date getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(Date issueDate) {
        this.issueDate = issueDate;
    }

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

    public Date getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(Date expiryDate) {
        this.expiryDate = expiryDate;
    }

    public Status getCardStatus() {
        return cardStatus;
    }

    public void setCardStatus(Status cardStatus) {
        this.cardStatus = cardStatus;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }
}
