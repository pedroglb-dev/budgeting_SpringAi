package com.budgeting.infrastructure.persistence.entity;

import com.budgeting.domain.Category;
import com.budgeting.domain.Transaction;
import com.budgeting.domain.TransactionId;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Data
@AllArgsConstructor // Lombok cria o construtor com todos os argumentos da classe
@NoArgsConstructor // lombok cria o construtor com 0 argumentos da classe -> JPA precisa de um no args constructor
public class TransactionEntity {
    @Id
    private UUID id;
    private String description;
    private long amount;

    @Enumerated(EnumType.STRING)
    private Category category;

    //Esse metodo aqui eh chamado de Mapper pois ele mapeia uma entidade para outra, nesse caso de transaction pra transaction entity que vai ser a entidade inserida no banco atraves do jpa
    public static TransactionEntity from(Transaction transaction){
        return new TransactionEntity(
                transaction.getId().uuid(),
                transaction.getDescription(),
                transaction.getAmount() ,
                transaction.getCategory());
    }

    //Mapper inverso, ele pega um TransactionEntity e instancia um objeto de transaction a partir dele
    public Transaction toDomain() {
        return new Transaction(
               new TransactionId(this.id),
                this.description,
                this.amount,
                this.category
        );
    }
}
