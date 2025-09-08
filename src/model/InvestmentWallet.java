package model;

import java.time.OffsetDateTime;
import java.util.UUID;
import java.util.stream.Stream;

public class InvestmentWallet extends Wallet {

    // Carteira de Investimento herda da Carteira

    // Atributos
    private final Investment investment; // (Investimento)
    private final AccountWallet account; // Carteira Bancária (Conta proprietária)
    
    // Construtor, Inicializa os atributos da carteira de Investimento
    public InvestmentWallet(final Investment investment, final AccountWallet account, final long amount) {
        super(BankService.INVESTMENT); // Tipo de serviço (Investimento)
        this.investment = investment;
        this.account = account;
        addMoney(account.reduceMoney(amount), getService(), "investment");
    }


    // Atualiza Rendimentos
    public void updateAmount(final long percent)
    {
        var amount = getFunds() * percent / 100;
        var history = new MoneyAudit(UUID.randomUUID(), getService(), "income", OffsetDateTime.now());

        var money = Stream.generate(() -> new Money(history)).limit(amount).toList();
        this.money.addAll(money);
    }


    // Métodos Getters
    public Investment getInvestment() {return investment;} // Retorna o produto do Investimento

    public AccountWallet getAccount() {return account;}  // Retorna a conta proprietária

    
}
