package model;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Stream;

import exception.NoFundsEnoughException;

public abstract class Wallet {
   
    private final BankService serviceType;  // Tipo de serviço
    protected final List<Money> money;   // Lista das Transações

    // OBS: Os valores armazenados em Long na Lista 'money' são centavos
    // Por exemplo: R$15.00 -> 1500 centavos

    // Initializing Client Wallet, Constructor
    // Inicializa com o tipo de serviço e a Lista
    public Wallet(BankService serviceType) 
    {
        this.serviceType = serviceType;
        this.money = new ArrayList<>();
    }


    protected List<Money> generateMoney(final long amount, final String description)
    {
        // Service History
        var history = new MoneyAudit(UUID.randomUUID(), serviceType, description, OffsetDateTime.now());

        return Stream.generate(() -> new Money(history)).limit(amount).toList();
    }


    // Adicionar dinheiro
    public void addMoney(final List<Money> money, final BankService service, final String description)
    {
        var history = new MoneyAudit(UUID.randomUUID(), service, description, OffsetDateTime.now());
        money.forEach(m -> m.addHistory(history));
        this.money.addAll(money);
    }

    public List<Money> reduceMoney(final long amount)
    {
        if (amount > money.size() || amount <= 0) // Validar antes de retirar o dinheiro
        {
            throw new NoFundsEnoughException("Fundos insuficientes. Disponível: " + money.size() + ", Solicitado: " + amount);
        }
        
        List<Money> toRemove = new ArrayList<>();
        for (int i=0; i<amount; i++)
        {
            // Remove de 'money' e adiciona na nova Lista 'toRemove'
            toRemove.add(this.money.removeFirst());
        }

        return toRemove;
    }


    // Return amount money, Método Getter retorna o saldo atual
    public long getFunds() {return money.size();}

    public List<MoneyAudit> getFinancialTransactions()
    {
        return money.stream().flatMap(m -> m.getHistory().stream()).toList();
    }

    // Método Getter retorna o Tipo de Serviço da Enum BankService
    public BankService getService() {return this.serviceType;}


    @Override
    public String toString() {   // Formatando a Saída do toString, aplicando sobrecarga de método
        return "Wallet{service=" + serviceType + 
        ", money= R$" + (money.size() / 100) + "." + (money.size() % 100) + "}";
    }

    
}
