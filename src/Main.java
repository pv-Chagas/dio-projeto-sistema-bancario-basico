import java.util.Arrays;
import java.util.Scanner;

import exception.AccountNotFoundException;
import exception.NoFundsEnoughException;
import exception.WalletNotFoundException;
import repository.AccountRepository;
import repository.InvestmentRepository;

import static java.time.format.DateTimeFormatter.ISO_DATE_TIME;

public class Main {
    
    private static final Scanner scanner = new Scanner(System.in);

    private static final AccountRepository accountRepository = new AccountRepository();
    private static final InvestmentRepository investmentRepository = new InvestmentRepository();
    public static void main(String[] args) {
        var stop = false;

        do {
            switch(menu())
            {
                case "1" -> createAccount(); // Criar conta
                case "2" -> createInvestment();  // Criar Investimento
                case "3" -> createWalletInvestment();  // Fazer um Investimento
                case "4" -> deposit();  // Depositar na conta
                case "5" -> withdraw();  // Sacar da conta
                case "6" -> transferToAccount();  // Transferência entre contas
                case "7" -> toInvest();    // Investir
                case "8" -> rescueInvestment();  // Sacar Investimento
                case "9" -> accountRepository.list().forEach(System.out::println);  // Listar contas
                case "10" -> investmentRepository.list().forEach(System.out::println);  // Listar Investimentos
                case "11" -> investmentRepository.listWallets().forEach(System.out::println);  // Listar carteiras de Investimentos
                case "12" -> {
                    investmentRepository.updateAmount();
                    System.out.println("Adjusted investments");
                }  // Atualizar investimentos
                case "13" -> checkHistory();  // Mostrar Histórico de Transações
                case "14" -> stop = true;  // Opção de Parada
                default -> System.out.println("Invalid Option. Try again.");
            }
        } while (!stop);
    }

    private static String menu() {

        System.out.println("================= WELCOME TO myDIO BANK =================");
        System.out.println("(1) - Create an account");
        System.out.println("(2) - Create an investment");
        System.out.println("(3) - Make an investment");
        System.out.println("(4) - Deposit to account");
        System.out.println("(5) - Withdraw from account"); // Sacar = Withdraw
        System.out.println("(6) - Transfer between accounts");
        System.out.println("(7) - Invest");
        System.out.println("(8) - Withdraw investment");  // Sacar = Withdraw
        System.out.println("(9) - List accounts");
        System.out.println("(10) - List investments");
        System.out.println("(11) - List investment wallets");
        System.out.println("(12) - Update investments");
        System.out.println("(13) - Check History");
        System.out.println("(14) - Exit");
        System.out.println("=========================================================");
        System.out.print("Select the desired operation: ");

        var option = scanner.next();  // Ler a opção digitada
        scanner.nextLine();   // Absorve o '\n' Enter do buffer

        return option;
    }


    // (1) - Create an account (Criar uma conta)
    private static void createAccount() {
        System.out.println("Enter the pix keys (separated by ';')");
        var pix = Arrays.stream(scanner.next().split(";")).toList();

        System.out.println("Enter the initial deposit amount");
        var amount = scanner.nextLong();
        var wallet = accountRepository.create(pix, amount);

        System.out.println("Account created: " + wallet);
    }


    // (2) - Create an investment (Criar um Investimento)
    private static void createInvestment() {
        System.out.println("Enter the investment tax");
        var tax = scanner.nextInt();

        System.out.println("Enter the initial deposit amount");
        var initFunds = scanner.nextLong();
        var investment = investmentRepository.create(tax, initFunds);

        System.out.println("Investment created: " + investment);
    }


    // (3) - Make an investment (Fazer um Investimento)
    private static void createWalletInvestment() {
        System.out.println("Enter the account's Pix key");
        var pix = scanner.next();
        var account = accountRepository.findByPix(pix);

        System.out.println("Enter the investment identifier (id)");
        var investmentId = scanner.nextInt();
        var investmentWallet = investmentRepository.initInvestment(account, investmentId);
        System.out.println("Investment wallet created: " + investmentWallet);
    }


    // (4) - Deposit to account (Depositar na conta)
    private static void deposit() {
        System.out.println("Enter the account's Pix key for deposit");
        var pix = scanner.next();
        System.out.println("Enter the amount to be deposited");
        var amount = scanner.nextLong();
        
        // Using Try/Catch
        try {accountRepository.deposit(pix, amount);}

        catch(AccountNotFoundException ex)
        {
            System.out.println(ex.getMessage());
        }
    }


    // (5) - Withdraw from account (Sacar de uma conta)
    private static void withdraw() {
        System.out.println("Enter the account's Pix key for withdraw");
        var pix = scanner.next();
        System.out.println("Enter the amount to be withdrawn");
        var amount = scanner.nextLong();
        
        // Using Try/Catch
        try {accountRepository.withdraw(pix, amount);}

        catch(NoFundsEnoughException | AccountNotFoundException ex)
        {
            System.out.println(ex.getMessage());
        }
    }


    // (6) - Transfer between accounts (Transferência entre contas)
    private static void transferToAccount() {
        System.out.println("Enter the pix key of the source account");
        var source = scanner.next();

        System.out.println("Enter the pix key of the destination account");
        var target = scanner.next();

        System.out.println("Enter the amount to be deposited");
        var amount = scanner.nextLong();
        
        // Using Try/Catch
        try {accountRepository.transferMoney(source, target, amount);}

        catch(AccountNotFoundException ex)
        {
            System.out.println(ex.getMessage());
        }
    }


    // (7) - toInvest (Investir)
    private static void toInvest() {
        System.out.println("Enter the account's Pix key for investment");
        var pix = scanner.next();
        System.out.println("Enter the amount to be invested");
        var amount = scanner.nextLong();
        
        // Using Try/Catch
        try {accountRepository.deposit(pix, amount);}

        catch(WalletNotFoundException | AccountNotFoundException ex)
        {
            System.out.println(ex.getMessage());
        }
    }


    // (8) - Withdraw investment (Sacar Investimento)
    private static void rescueInvestment() {
        System.out.println("Enter the account's Pix key for redeem the investment");
        var pix = scanner.next();
        System.out.println("Enter the amount to be withdrawn");
        var amount = scanner.nextLong();
        
        // Using Try/Catch
        try {investmentRepository.withdraw(pix, amount);}

        catch(NoFundsEnoughException | AccountNotFoundException ex)
        {
            System.out.println(ex.getMessage());
        }
    }


    // (13) - Withdraw investment (Histórico da conta)
    private static void checkHistory() {
        System.out.println("Enter the account's Pix key to check the statement");
        var pix = scanner.next();

        try {
            var sortedHistory = accountRepository.getHistory(pix);
            sortedHistory.forEach((k, v) -> {
                System.out.println(k.format(ISO_DATE_TIME));
                System.out.println(v.getFirst().transactionId());
                System.out.println(v.getFirst().description());
                System.out.println("R$" + (v.size() / 100) + "." + (v.size() % 100));
            });
        } catch(AccountNotFoundException ex) {
            System.out.println(ex.getMessage());
        }
    }
}
