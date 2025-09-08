package model;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Stream;

public class AccountWallet extends Wallet {

    // Atributo Lista Chave pix (Guarda as chaves em uma lista)
    private final List<String> pix;

    // Constructor 1 (Inicializa o serviço como 'ACCOUNT' e guarda a chave Pix informada)
    public AccountWallet(final List<String> pix)
    {
        super(BankService.ACCOUNT);
        this.pix = pix;
    }

    // Method overload from Wallet Class
    public void addMoney(final long amount, final String description)
    {
        var money = generateMoney(amount, description);
        this.money.addAll(money);
    }

    // Constructor 2
    public AccountWallet(final long amount, final List<String> pix)
    {
        super(BankService.ACCOUNT);  // Tipo de serviço (Conta)
        this.pix = pix;
        addMoney(amount, "valor de criação da conta");
    }

    // Return Pix key, Método Getter retorna a chave pix
    public List<String> getPix() {return pix;}

    // Atualização da quantia de dinheiro
    public void updateAmount(final long percent)
    {
        var amount = getFunds() * percent / 100;
        var history = new MoneyAudit(UUID.randomUUID(), getService(), "rendimentos", OffsetDateTime.now());
        var money = Stream.generate(() -> new Money(history)).limit(amount).toList();
        
        this.money.addAll(money);
    }
}
