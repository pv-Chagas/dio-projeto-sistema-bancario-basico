package model;

import java.time.OffsetDateTime;
import java.util.UUID;

public record MoneyAudit(
    UUID transactionId, // Identificador (id) da transação
    BankService Service,  // Service that was used
    String description,       // description about service
    OffsetDateTime createdAt) // Data de criação da transação
{ }
