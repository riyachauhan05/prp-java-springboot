package com.example.demo.repository;

import com.arangodb.springframework.annotation.Query;
import com.arangodb.springframework.repository.ArangoRepository;
import com.example.demo.model.Transaction;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface TransactionRepository extends ArangoRepository<Transaction, String> {

    @Query("FOR t IN transactions FILTER t.user == @user RETURN t")
    List<Transaction> findByUser(@Param("user") String userId);
}
