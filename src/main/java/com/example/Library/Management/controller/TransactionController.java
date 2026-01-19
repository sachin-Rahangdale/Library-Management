package com.example.Library.Management.controller;

import com.example.Library.Management.exception.TransactionNotFoundException;
import com.example.Library.Management.model.Transaction;
import com.example.Library.Management.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
    @Autowired
    TransactionService transactionService;

    @PostMapping("/add/{cardId}/{bookId}")
    public ResponseEntity<Transaction> createTransaction(@PathVariable int cardId, @PathVariable int bookId){

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(transactionService
                        .createTransaction(cardId,bookId));
    }

    @GetMapping("/get/{transId}")
    public ResponseEntity<Transaction> getTransactionById(@PathVariable int transId){
        try{
            return ResponseEntity.ok(transactionService.getTransactionById(transId));
        }catch (TransactionNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @GetMapping("/getAll")
    public ResponseEntity<List<Transaction>> getAllTransaction(){
        try{
            return ResponseEntity.ok(transactionService.getAllTraction());
        }catch (TransactionNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @PutMapping("/submit/{cardId}/{bookId}")
    public ResponseEntity<Transaction> submitBook(
            @PathVariable int cardId,
            @PathVariable int bookId) {

        return ResponseEntity.ok(
                transactionService.submitBook(cardId, bookId));
    }
}
