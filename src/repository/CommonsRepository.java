package repository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Stream;

import exception.NoFundsEnoughException;
import model.Wallet;
import model.BankService;
import model.Money;
import model.MoneyAudit;

// import lombok.NoArgsConstructor;
// import static lombok.AccessLevel.PRIVATE;

// @NoArgsConstructor(access = PRIVATE)

public final class CommonsRepository {

    // Verifica se o remetente possui a quantia igual ou maior de dinheiro para fazer a transação
    // Uma forma de validação de valores
    public static void checkFundsForTransaction(final Wallet source, final long amount)
    {
        if (source.getFunds() < amount)
        {
            throw new NoFundsEnoughException("Your account does not have enough funds to complete this transaction.");
        }
    }

    public static List<Money> generateMoney(final UUID transactionId, final long funds, final String description)
    {
        var history = new MoneyAudit(transactionId, BankService.ACCOUNT, description, OffsetDateTime.now());

        return Stream.generate(() -> new Money(history)).limit(funds).toList();
    }
}
