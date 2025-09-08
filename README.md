# Desafio de Projeto da DIO: Criando um Aplicativo de Controle de Transações Financeiras com POO 💰

## 📋 Visão Geral do Projeto

Este projeto implementa um sistema bancário utilizando os princípios fundamentais da **Programação Orientada a Objetos (POO)** em Java. A aplicação simula um sistema bancário básico que permite a criação de contas, depósitos, saques, transferências via PIX, criação de investimentos e acompanhamento de histórico de transações.

## 📌 Conceitos de POO Aplicados

### 1. **Abstração** 🎭
- **Classe Abstrata `Wallet`**: Define o comportamento comum de todas as carteiras do sistema, além disso, é uma classe que não pode ser instanciada.
- **Interface implícita**: Através de métodos abstratos e concretos

### 2. **Encapsulamento** 🔒
- **Atributos privados/protegidos**: `private final BankService serviceType`, `protected final List<Money> money`
- **Métodos públicos controlados**: Acesso aos dados apenas através de métodos específicos

### 3. **Herança** 👨‍👦
- **`AccountWallet` herda de `Wallet`**: Especialização para contas bancárias
- **Reutilização de código**: Métodos da classe pai são aproveitados, evitando repetição de código.

### 4. **Polimorfismo** 🎪
- **Diferentes tipos de carteira**: Conta corrente, investimento, etc.
- **Comportamentos específicos**: Cada tipo implementa suas particularidades

---

## 🏗️ Arquitetura das Classes Modelo

### 📁 **Wallet.java** - Classe Abstrata Base

```java
public abstract class Wallet
```

**🎯 Propósito**: Classe base que define o comportamento comum de todas as carteiras do sistema.

#### 🔧 **Atributos Principais**

| Atributo | Tipo | Visibilidade | Descrição |
|----------|------|--------------|-----------|
| `serviceType` | `BankService` | `private final` | Tipo de serviço bancário (ACCOUNT/INVESTMENT) |
| `money` | `List<Money>` | `protected final` | Lista de objetos Money que representam o dinheiro |

#### ⚙️ **Métodos**

**🏗️ Construtor da Classe Wallet**
```java
public Wallet(BankService serviceType)
```
- **Função**: Inicializa a carteira com o tipo de serviço e a Lista de dinheiro (Money)
- **POO**: Encapsulamento - controla como objetos são criados

**💰 Geração de Dinheiro**
```java
protected List<Money> generateMoney(final long amount, final String description)
```
- **Função**: Cria objetos Money com histórico de auditoria
- **POO**: Abstração - esconde a complexidade da criação
- **Parâmetros**: 
  - `amount`: quantidade de dinheiro
  - `description`: descrição da transação

**📊 Consulta de Fundos**
```java
public long getFunds()
```
- **Função**: Retorna o saldo atual (tamanho da lista)
- **POO**: Encapsulamento - acesso controlado aos dados

**➕ Adicionar Dinheiro**
```java
public void addMoney(final List<Money> money, final BankService service, final String description)
```
- **Função**: Adiciona dinheiro à carteira com histórico
- **POO**: Modificação controlada do estado interno

**➖ Reduzir Dinheiro**
```java
public List<Money> reduceMoney(final long amount)
```

**📊 Obter Transações Financeiras**
```java
public List<MoneyAudit> getFinancialTransactions()
```
- **Função**: Retorna histórico completo de todas as transações da carteira
- **Algoritmo**: Stream → FlatMap → Coleta histórico de todos os objetos Money
- **POO**: Encapsulamento - acesso controlado ao histórico consolidado
- **Uso**: Base para relatórios e consultas de histórico

#### 🎨 **Método toString() Personalizado**
```java
@Override
    public String toString() {   // Formatando a Saída do toString, aplicando sobrecarga de método
        return "Wallet{service=" + serviceType + 
        ", money= R$" + (money.size() / 100) + "." + (money.size() % 100) + "}";
    }
```

---

### 📁 **BankService.java** - Enum de Serviços

```java
public enum BankService {
    ACCOUNT, INVESTMENT;
}
```

**🎯 Propósito**: Define os tipos de serviços bancários disponíveis.

#### 🏷️ **Valores do Enum**
- **`ACCOUNT`**: Representa serviços de conta corrente
- **`INVESTMENT`**: Representa serviços de investimento

**💡 Vantagens do Enum**:
- ✅ **Type Safety**: Evita valores inválidos
- ✅ **Legibilidade**: Código mais claro e expressivo
- ✅ **Manutenibilidade**: Fácil adição de novos tipos

---

### 📁 **MoneyAudit.java** - Record de Auditoria

```java
public record MoneyAudit(
    UUID transactionId, 
    BankService targetService,
    String description,
    OffsetDateTime createdAt
)
```

**🎯 Propósito**: Registra informações de auditoria para cada transação financeira.

#### 📋 **Componentes do Record**

| Campo | Tipo | Descrição | Exemplo |
|-------|------|-----------|---------|
| `transactionId` | `UUID` | Identificador único da transação | 123
| `targetService` | `BankService` | Serviço que processou a transação | ACCOUNT ou INVESTMENT
| `description` | `String` | Descrição detalhada da operação | "Criação de conta"
| `createdAt` | `OffsetDateTime` | Timestamp de quando foi criada |  2025-09-06T16:53:16-03:00

**💡 Vantagens do Record**:
- ✅ **Imutabilidade**: Dados não podem ser alterados após criação
- ✅ **Métodos automáticos**: `equals()`, `hashCode()`, `toString()` gerados automaticamente
- ✅ **Menos código**: Sintaxe concisa e expressiva

---

### 📁 **Money.java** - Classe de Dinheiro

```java
public class Money
```

**🎯 Propósito**: Representa uma unidade monetária com histórico completo de transações.

#### 🔧 **Atributos**

```java
private final List<MoneyAudit> history = new ArrayList<>();
```
- **Tipo**: Lista de auditorias
- **Visibilidade**: Private (encapsulamento)
- **Imutabilidade**: Final - referência não pode mudar

#### ⚙️ **Métodos**

**🏗️ Construtor da Classe Money**
```java
public Money(final MoneyAudit history)
```
- **Função**: Inicializa o dinheiro com histórico inicial
- **POO**: Garante que todo Money tem pelo menos um registro

**📝 Adicionar Histórico**
```java
public void addHistory(final MoneyAudit history)
```
- **Função**: Adiciona nova entrada ao histórico
- **POO**: Modificação controlada do estado

**📖 Obter Histórico**
```java
public List<MoneyAudit> getHistory()
```
- **Função**: Retorna o histórico completo
- **POO**: Acesso controlado aos dados internos

---

### 📁 **AccountWallet.java** - Carteira de Conta Bancária

```java
public class AccountWallet extends Wallet
```

**🎯 Propósito**: Classe Filha que herda da classe Pai `Wallet` para representar contas bancárias tradicionais com chaves PIX.

#### 🧬 **Herança em Ação**
- **Herda de**: `Wallet` (classe abstrata)
- **Especializa**: Adiciona funcionalidades específicas de conta corrente
- **Polimorfismo**: Pode ser tratada como `Wallet` ou `AccountWallet`

#### 🔧 **Atributos Específicos**

| Atributo | Tipo | Visibilidade | Descrição |
|----------|------|--------------|-----------|
| `pix` | `List<String>` | `private final` | Lista de chaves PIX da conta |

#### ⚙️ **Construtores**

**🏗️ Construtor Simples**
```java
public AccountWallet(final List<String> pix)
```
- **Função**: Cria conta vazia com chaves PIX
- **POO**: Chama `super(BankService.ACCOUNT)` - reutilização de código

**🏗️ Construtor com Valor Inicial**
```java
public AccountWallet(final long amount, final List<String> pix)
```
- **Função**: Cria conta com saldo inicial
- **POO**: Sobrecarga de construtor - flexibilidade de criação
- **Automatização**: Chama `addMoney()` automaticamente

#### 🛠️ **Métodos**

**💰 Adicionar Dinheiro Simplificado**
```java
public void addMoney(final long amount, final String description)
```
- **Função**: Versão simplificada do método da classe pai
- **POO**: **Sobrecarga de método** - mesmo nome, parâmetros diferentes
- **Vantagem**: Interface mais simples para operações de conta

**🔑 Obter Chaves PIX**
```java
public List<String> getPix()
```
- **Função**: Retorna lista de chaves PIX
- **POO**: Getter - acesso controlado aos dados

**📈 Atualizar Rendimentos**
```java
public void updateAmount(final long percent)
```
- **Função**: Aplica rendimentos percentuais à conta
- **Cálculo**: `getFunds() * percent / 100`
- **Histórico**: Cria auditoria automática como "rendimentos"

---

### 📁 **Investment.java** - Record de Investimento

```java
public record Investment(
    long id,
    long tax,
    long initialFunds
)
```

**🎯 Propósito**: Representa um produto de investimento disponível no banco.

#### 📋 **Componentes do Record**

| Campo | Tipo | Descrição | Exemplo |
|-------|------|-----------|---------|
| `id` | `long` | Identificador único do investimento | 1001 |
| `tax` | `long` | Taxa de rendimento (em percentual) | 12 (= 12%) |
| `initialFunds` | `long` | Valor mínimo para investir (centavos) | 10000 (= R$ 100,00) |

#### 🎨 **Método toString() Personalizado**
```java
@Override
public String toString() {
    return "Investment{" +
    "id=" + id +
    ", tax=" + tax + "%" +
    ", initialFunds=" + (initialFunds / 100) + "." + (initialFunds % 100) +
    "};
}
```

**💡 Benefícios**:
- ✅ **Formatação monetária**: Converte centavos para reais
- ✅ **Legibilidade**: Apresentação clara dos dados
- ✅ **Debugging**: Facilita identificação durante desenvolvimento

---

### 📁 **InvestmentWallet.java** - Carteira de Investimento

```java
public class InvestmentWallet extends Wallet
```

**🎯 Propósito**: Carteira especializada para gerenciar investimentos de uma conta bancária.

#### 🧬 **Composição e Herança**
- **Herda de**: `Wallet` (reutilização de funcionalidades base)
- **Composta por**: `Investment` + `AccountWallet`

#### 🔧 **Atributos de Composição**

| Atributo | Tipo | Visibilidade | Descrição |
|----------|------|--------------|-----------|
| `investment` | `Investment` | `private final` | Produto de investimento |
| `account` | `AccountWallet` | `private final` | Conta proprietária |

#### 🏗️ **Construtor da Classe InvestmentWallet**
```java
// Construtor, Inicializa os atributos da carteira de Investimento
    public InvestmentWallet(final Investment investment, final AccountWallet account, final long amount) {
        super(BankService.INVESTMENT); // Tipo de serviço (Investimento)
        this.investment = investment;
        this.account = account;
        addMoney(account.reduceMoney(amount), getService(), "investment");
    }
```

**🔄 Fluxo de Criação**:
1. **Chama super**: `super(BankService.INVESTMENT)`
2. **Armazena referências**: `investment` e `account`
3. **Transfere fundos**: `account.reduceMoney(amount)` 
4. **Adiciona à carteira**: `addMoney(..., "investment")`

#### ⚙️ **Métodos**

**📈 Atualizar Rendimentos**
```java
public void updateAmount(final long percent)
```
- **Função**: Aplica juros sobre o investimento
- **Diferença da AccountWallet**: Usa "income" como descrição
- **POO**: **Polimorfismo** - mesmo método, comportamento específico

**🔍 Getters de Composição**
```java
public Investment getInvestment() {return investment;}
public AccountWallet getAccount() {return account;}
```
- **Função**: Acesso às entidades compostas
- **POO**: **Encapsulamento** - acesso controlado

---

## 🚨 **Sistema de Exceções Customizadas**

O projeto implementa um robusto sistema de tratamento de exceções customizadas, todas herdando de `RuntimeException` para facilitar o tratamento de erros específicos do domínio bancário.

### 📊 **Tabela de Exceções do Sistema**

| Exceção | Contexto de Uso | Quando é Lançada | Exemplo de Cenário |
|---------|----------------|------------------|-------------------|
| 🔑 `PixDuplicatedException` | Criação de contas | PIX já está em uso por outra conta | Tentar criar conta com PIX existente |
| 💰 `NoFundsEnoughException` | Operações financeiras | Saldo insuficiente para operação | Saque maior que saldo disponível |
| 👤 `AccountNotFoundException` | Busca de contas | Conta não encontrada pelo PIX | Buscar conta com PIX inexistente |
| 💼 `WalletNotFoundException` | Operações de carteira | Carteira não localizada | Acessar carteira que não existe |
| 📈 `InvestmentNotFoundException` | Gestão de investimentos | Produto de investimento não encontrado | Buscar investimento com ID inválido |
| 🔗 `AccountWithInvestment` | Exclusão de contas | Tentativa de excluir conta com investimentos ativos | Deletar conta que possui investimentos |


---

## 🗄️ **Camada de Repositórios**

O projeto implementa o padrão **Repository** para separar a lógica de acesso aos dados da lógica de negócio, proporcionando uma arquitetura mais limpa e organizada.

### 🏗️ **Arquitetura dos Repositórios**

```
📁 repository/
├── 🔧 CommonsRepository.java    (Utilitários comuns)
├── 👤 AccountRepository.java    (Gestão de contas)
└── 📈 InvestmentRepository.java (Gestão de investimentos)
```

---

### 📁 **CommonsRepository.java** - Utilitários Compartilhados

```java
public final class CommonsRepository
```

**🎯 Propósito**: Classe utilitária com métodos estáticos compartilhados entre todos os repositórios.

#### 🔧 **Características**
- **`final`**: Não pode ser estendida
- **Métodos estáticos**: Funções de uso geral

#### ⚙️ **Métodos Principais**

**🛡️ Validação de Fundos**
```java
public static void checkFundsForTransaction(final Wallet source, final long amount)
```
- **Função**: Verifica se a carteira possui fundos suficientes
- **Parâmetros**: 
  - `source`: Carteira de origem
  - `amount`: Valor a ser validado
- **Exceção**: Lança `NoFundsEnoughException` se insuficiente
- **Uso**: Validação antes de transferências e saques

**💰 Geração de Dinheiro**
```java
public static List<Money> generateMoney(final UUID transactionId, final long funds, final String description)
```
- **Função**: Factory method para criar objetos Money
- **Benefícios**: Centraliza criação de dinheiro com auditoria
- **Parâmetros**:
  - `transactionId`: ID único da transação
  - `funds`: Quantidade de dinheiro
  - `description`: Descrição da operação

---

### 📁 **AccountRepository.java** - Repositório de Contas

```java
public class AccountRepository
```

**🎯 Propósito**: Gerencia todas as operações relacionadas a contas bancárias (CRUD + operações financeiras).

#### 🗃️ **Atributo 'accounts'**
```java
private List<AccountWallet> accounts = new ArrayList<>();
```
- **Tipo**: Lista em memória (simulação de banco de dados)
- **Encapsulamento**: `private` - acesso controlado

#### ⚙️ **Operações CRUD**

**🆕 Criar Conta**
```java
public AccountWallet create(final List<String> pix, final long initialFunds)
```
- **Validações**: 
  - ✅ Verifica duplicação de PIX
  - ✅ Lança `PixDuplicatedException` se PIX já existe
- **Fluxo**: Cria → Adiciona à lista → Retorna conta


**🔍 Buscar por PIX**
```java
public AccountWallet findByPix(final String pix)
```
- **Algoritmo**: Stream → Filter → FindFirst → OrElseThrow
- **Exceção**: `AccountNotFoundException` se não encontrar
- **Uso**: Base para todas as operações que precisam localizar conta

#### 💰 **Operações Financeiras**

**📥 Depósito**
```java
public void deposit(final String pix, final long fundsAmount)
```
- **Fluxo**: Encontra conta → Adiciona dinheiro
- **Simplicidade**: Delega para `AccountWallet.addMoney()`

**📤 Saque**
```java
public long withdraw(final String pix, final long amount)
```
- **Validações**: 
  - ✅ Verifica fundos via `checkFundsForTransaction()`
  - ✅ Chama `reduceMoney()` da carteira
- **Retorno**: Valor sacado para confirmação

**🔄 Transferência**
```java
public void transferMoney(final String sourcePix, final String targetPix, final long amount)
```
- **Operação Atômica**:
  1. Localiza conta origem e destino
  2. Valida fundos na origem
  3. Remove da origem → Adiciona no destino
  4. Registra histórico com mensagem personalizada

#### 📊 **Consultas e Relatórios**

**📈 Histórico de Transações**
```java
public Map<OffsetDateTime, List<MoneyAudit>> getHistory(final String pix)
```
- **Algoritmo**: Reflexão para acessar timestamp
- **Agrupamento**: Por OffsetDateTime usando Collectors.groupingBy()
- **Fallback**: OffsetDateTime.now() se reflexão falhar

**📋 Listar Contas**
```java
public List<AccountWallet> list()
```
- **Função**: Retorna todas as contas para administrativo

---

### 📁 **InvestmentRepository.java** - Repositório de Investimentos

```java
public class InvestmentRepository
```

**🎯 Propósito**: Gerencia produtos de investimento e carteiras de investimento dos clientes.

#### 🗃️ **Atributos Principais**

| Atributo | Tipo | Visibilidade | Descrição |
|----------|------|--------------|-----------|
| `investments` | `List<Investment>` | `private final` | Lista de Objetos Investiment que representam os investimentos |
| `wallets` | `List<InvestmentWallet>` | `private final` | Lista de objetos InvestmentWallet que representam as carteiras de investimento |
| `nextId` | `long` | `private long` | Gerador de IDs |

```java
private final List<Investment> investments = new ArrayList<>();      // Produtos disponíveis
private final List<InvestmentWallet> wallets = new ArrayList<>();   // Carteiras dos clientes
private long nextId = 0;                                            // Gerador de IDs
```

#### 🆕 **Gestão de Produtos**

**📈 Criar Investimento**
```java
public Investment create(final long tax, final long initialFunds)
```
- **Auto-incremento**: `nextId++` para IDs únicos
- **Factory**: Cria record Investment com parâmetros
- **Armazenamento**: Adiciona à lista de produtos

**🔍 Buscar por ID**
```java
public Investment findById(final long id)
```
- **Algoritmo**: Stream → Filter por ID → FindFirst
- **Exceção**: `InvestmentNotFoundException` se não encontrar

#### 💼 **Gestão de Carteiras de Investimento**

**🚀 Inicializar Investimento**
```java
public InvestmentWallet initInvestment(final AccountWallet account, final long id)
```
- **Validações**:
  - ✅ Verifica se conta já tem investimento ativo
  - ✅ Valida fundos suficientes na conta
  - ✅ Lança `AccountWithInvestment` se já investindo
- **Fluxo**: Encontra produto → Cria carteira → Remove da conta → Adiciona aos investimentos

**💰 Depósito em Investimento**
```java
public InvestmentWallet deposit(final String pix, final long funds)
```
- **Operação**: Transfere da conta para investimento
- **Fluxo**: Encontra carteira → Remove da conta → Adiciona ao investimento

**💸 Saque de Investimento**
```java
public InvestmentWallet withdraw(final String pix, final long funds)
```
- **Validações**: Verifica fundos no investimento
- **Operação Reversa**: Remove do investimento → Adiciona na conta
- **Auto-cleanup**: Remove carteira se saldo zero

**🔍 Buscar Carteira por PIX**
```java
public InvestmentWallet findWalletByAccountPix(final String pix)
```
- **Algoritmo**: Busca carteira através do PIX da conta vinculada
- **Exceção**: `WalletNotFoundException` se não encontrar

#### 📊 **Operações de Sistema**

**📈 Atualizar Rendimentos**
```java
public void updateAmount()
```
- **Função**: Aplica taxa de juros a todas as carteiras
- **Algoritmo**: ForEach → Aplica taxa do produto → Atualiza saldo
- **Automação**: Processa todos os investimentos de uma vez

**📋 Métodos de Listagem**
```java
public List<Investment> list()              // Lista produtos
public List<InvestmentWallet> listWallets() // Lista carteiras ativas
```

---

