package com.example.Library.Management.service;

import com.example.Library.Management.Enums.TransactionStatus;
import com.example.Library.Management.exception.BookNotFoundException;
import com.example.Library.Management.exception.CardNotFoundException;
import com.example.Library.Management.exception.TransactionNotFoundException;
import com.example.Library.Management.model.Book;
import com.example.Library.Management.model.Card;
import com.example.Library.Management.model.Transaction;
import com.example.Library.Management.repository.BookRepo;
import com.example.Library.Management.repository.CardRepo;
import com.example.Library.Management.repository.TransactionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {
    @Autowired
    TransactionRepo transactionRepo;
    @Autowired
    BookRepo bookRepo;
    @Autowired
    CardRepo cardRepo;
// for book issue
    public Transaction createTransaction(int cardId,int bookId){
        Book book = bookRepo.findById(bookId)
                .orElseThrow(()-> new BookNotFoundException("Book not found with Id"+bookId));
        Card card = cardRepo.findById(cardId)
                .orElseThrow(()->
                        new CardNotFoundException
                                ("card not found with Id "+cardId));
        Transaction trans = new Transaction();
        trans.setBook(book);
        trans.setCard(card);
        trans.setTransactionStatus(TransactionStatus.ISSUED);
        transactionRepo.save(trans);
        return trans;
    }
    public Transaction getTransactionById(int transId){
        return transactionRepo.findById(transId)
                .orElseThrow(()->
                        new TransactionNotFoundException("transaction not found with id"+transId));
    }
    public List<Transaction> getAllTraction(){
        return transactionRepo.findAll();
    }
    //for book submit
//    public Transaction submitBook(int bookId,int cardId){
//        Book book = bookRepo.findById(bookId)
//                .orElseThrow(()-> new BookNotFoundException("Book not found with Id"+bookId));
//        Card card = cardRepo.findById(cardId)
//                .orElseThrow(()->
//                        new CardNotFoundException
//                                ("card not found with Id "+cardId));
//        Transaction trans = new Transaction();
//        trans.setTransactionStatus(TransactionStatus.SUBMITTED);
//        transactionRepo.save(trans);
//        return trans;
//
//    }


}
