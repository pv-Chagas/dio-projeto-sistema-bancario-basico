package repository;

import static repository.CommonsRepository.checkFundsForTransaction;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import exception.AccountNotFoundException;
import exception.PixDuplicatedException;
import model.AccountWallet;
import model.MoneyAudit;

public class AccountRepository {

    // Declarando a lista de contas
    private List<AccountWallet> accounts = new ArrayList<>();

    public AccountWallet create(final List<String> pix, final long initialFunds)
    {
        if (!accounts.isEmpty()) // Verificando se a lista 'accounts' não está vazia
        {
            var pixDuplicated = accounts.stream().flatMap(a -> a.getPix().stream()).toList();
            for (var p : pixDuplicated)
            {
                 // Verificando se a chave pix já está em uso (Evita chaves pix duplicadas)
                if (pixDuplicated.contains(p))
                {
                    throw new PixDuplicatedException("Pix '" + p + "' is already in use");
                }
            }
        }
        var newAccount = new AccountWallet(initialFunds, pix);
        accounts.add(newAccount);
        return newAccount;
    }

    public void deposit(final String pix, final long fundsAmount)
    {
        var target = findByPix(pix);
        target.addMoney(fundsAmount, "deposit");
    }

    public long withdraw(final String pix, final long amount)
    {
        var source = findByPix(pix);
        checkFundsForTransaction(source, amount);
        source.reduceMoney(amount);
        return amount;
    }

    public void transferMoney(final String sourcePix, final String targetPix, final long amount)
    {
        var source = findByPix(sourcePix);
        // Verifica se a pessoa que faz a transferência de dinheiro tem o valor que deseja transferir.
        checkFundsForTransaction(source, amount);
        var target = findByPix(targetPix);
        var message = "pix sent from '" + sourcePix + "' to '" + targetPix + "'";

        // 'addMoney' adiciona o dinheiro à conta do destinatário (target) a partir do dinheiro sacado do remetente (source) usando 'reduceMoney'.
        target.addMoney(source.reduceMoney(amount), source.getService(), message);
    }


    // Método para encontrar a chave pix guardada na lista 'accounts'
    public AccountWallet findByPix(final String pix)
    {
        return accounts.stream()
                .filter(a -> a.getPix().contains(pix))  // Filtra pelo Pix com a mesma chave informada
                .findFirst()   // Pega o primeiro que encontrar
                .orElseThrow(() -> new AccountNotFoundException("The account with the pix key '" + pix + "' does not exist or has been closed"));  // Excessão lançada caso não encontre a chave
    }

    public Map<OffsetDateTime, List<MoneyAudit>> getHistory(final String pix) {
        var account = findByPix(pix);
        var transactions = account.getFinancialTransactions();
        
        return transactions.stream()
            .collect(Collectors.groupingBy(audit -> {
                try {
                    // Usando reflexão para acessar o campo timestamp do record
                    var timestampMethod = audit.getClass().getMethod("timestamp");
                    return (OffsetDateTime) timestampMethod.invoke(audit);
                } catch (Exception e) {
                    // Fallback para timestamp atual se não conseguir acessar
                    return OffsetDateTime.now();
                }
            }));
    }

    public List<AccountWallet> list() {return this.accounts;}
}
