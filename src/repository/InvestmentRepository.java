package repository;

import static repository.CommonsRepository.checkFundsForTransaction;

import java.util.ArrayList;
import java.util.List;

import exception.AccountWithInvestment;
import exception.InvestmentNotFoundException;
import exception.WalletNotFoundException;
import model.AccountWallet;
import model.Investment;
import model.InvestmentWallet;

public class InvestmentRepository {
    
    private final List<Investment> investments = new ArrayList<>();  // Investimentos disponíveis
    private final List<InvestmentWallet> wallets = new ArrayList<>();  // Lista de Carteiras de Investimentos
    private long nextId = 0;  // Inicializado com 0 para evitar erros

    public Investment create(final long tax, final long initialFunds)
    {
        this.nextId++;
        var investment = new Investment(this.nextId, tax, initialFunds);
        investments.add(investment);
        return investment;
    }

    public InvestmentWallet initInvestment(final AccountWallet account, final long id)
    {
        if (!wallets.isEmpty())  // Verifica se a lista não está vazia
        {
            var accountsInUse = wallets.stream().map(InvestmentWallet::getAccount).toList();

            if (accountsInUse.contains(account))
            {
                throw new AccountWithInvestment("Account '" + account + "' already has an investment");
            }
        }

        var investment = findById(id);  // search for id
        checkFundsForTransaction(account, investment.initialFunds());
        var wallet = new InvestmentWallet(investment, account, investment.initialFunds());
        wallets.add(wallet);
        return wallet;
    }

    public InvestmentWallet deposit(final String pix, final long funds)
    {
        var wallet = findWalletByAccountPix(pix);
        wallet.addMoney(wallet.getAccount().reduceMoney(funds), wallet.getService(), "Investment");
        return wallet;
    }

    // cash withdrawal (Saque de dinheiro)
    public InvestmentWallet withdraw(final String pix, final long funds)
    {
        var wallet = findWalletByAccountPix(pix);
        checkFundsForTransaction(wallet, funds);
        wallet.getAccount().addMoney(wallet.reduceMoney(funds), wallet.getService(), "Withdrawal of investments");

        if (wallet.getFunds() == 0) {wallets.remove(wallet);}

        return wallet;
    }

    // Atualização de Rendimentos
    public void updateAmount()
    {
        wallets.forEach(w -> w.updateAmount(w.getInvestment().tax()));
    }

    public Investment findById(final long id)
    {
        return investments.stream()
                    .filter(a -> a.id() == id)
                    .findFirst()
                    .orElseThrow(() -> new InvestmentNotFoundException("The investment '" + id + "' was not found"));
    }


    // Encontrar a conta com a mesma chave do pix informado
    public InvestmentWallet findWalletByAccountPix(final String pix)
    {
        return wallets.stream()
                    .filter(w -> w.getAccount().getPix().contains(pix))
                    .findFirst()
                    .orElseThrow(() -> new WalletNotFoundException("The wallet was not found"));
    }


    // Métodos de Listagem
    public List<InvestmentWallet> listWallets() {return this.wallets;}
    public List<Investment> list() {return this.investments;}
}
