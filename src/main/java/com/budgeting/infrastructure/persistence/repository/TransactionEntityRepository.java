package com.budgeting.infrastructure.persistence.repository;

import com.budgeting.domain.Category;
import com.budgeting.infrastructure.persistence.entity.TransactionEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.UUID;

public interface TransactionEntityRepository extends CrudRepository<TransactionEntity, UUID> {

    //cria uma query derivda pelo Spring Data a partir do nome do metodo
    List<TransactionEntity> findAllByCategory(Category category);
}
