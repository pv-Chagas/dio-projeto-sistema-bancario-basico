package model;

import java.util.ArrayList;
import java.util.List;

public class Money {

    // Atributo private Lista que guardará o histórico do dinheiro Auditado
    private final List<MoneyAudit> history = new ArrayList<>();

    // Construtor da Classe Money poderá ser inicializado com o histórico
    public Money(final MoneyAudit history) {this.history.add(history);}

    // Método 'addHistory' serve para adicionar um novo histórico a lista history
    public void addHistory(final MoneyAudit history) {this.history.add(history);}

    // Método getter para retornar o histórico
    public List<MoneyAudit> getHistory() {return this.history;}

}
