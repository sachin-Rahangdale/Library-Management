package com.example.Library.Management.model;

import com.example.Library.Management.Enums.TransactionStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.util.Date;

@Entity
@Table(name = "transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int transactionId;
    @Enumerated(EnumType.STRING)
    TransactionStatus transactionStatus;
    @CreationTimestamp
    private Date date;

    private double Amount;

    @ManyToOne
    @JsonIgnore
    @JoinColumn
    Card card;

    @ManyToOne
    @JsonIgnore
    @JoinColumn
    Book book;

    public Transaction() {
    }

    public Transaction(int transactionId, TransactionStatus transactionStatus, Date date, Card card, Book book) {
        this.transactionId = transactionId;
        this.transactionStatus = transactionStatus;
        this.date = date;
        this.card = card;
        this.book = book;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

    public TransactionStatus getTransactionStatus() {
        return transactionStatus;
    }

    public void setTransactionStatus(TransactionStatus transactionStatus) {
        this.transactionStatus = transactionStatus;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Card getCard() {
        return card;
    }

    public void setCard(Card card) {
        this.card = card;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }
}
