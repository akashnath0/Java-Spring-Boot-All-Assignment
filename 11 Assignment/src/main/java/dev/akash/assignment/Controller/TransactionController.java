package dev.akash.assignment.Controller;

import dev.akash.assignment.Transaction;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    List<Transaction> transactions = new ArrayList<>();

    @GetMapping
    public List<Transaction> ShowAllTransactionOrType(
            @RequestParam(required = false) String type) {

        if(type == null) {
            return transactions;
        }

        List<Transaction> result = new ArrayList<>();

        for(Transaction transaction : transactions) {
            if(transaction.getType().equalsIgnoreCase(type)) {
                result.add(transaction);
            }
        }

        return result;
    }

    @GetMapping("/{id}")
    public Transaction ShowTransactionById(@PathVariable Integer id){

        for(Transaction transaction : transactions) {
            if(transaction.getId() == id){
                return transaction;
            }
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public void DeleteTransaction(@PathVariable Integer id) {

        transactions.removeIf(t -> t.getId() == id);
    }

    @PostMapping
    public Transaction SaveTransaction(@RequestBody Transaction transaction) {

        transactions.add(transaction);
        return transaction;
    }
}