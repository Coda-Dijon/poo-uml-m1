package spacetaxi;

/**
 * Client de la Banque Galactique, fourni par la banque. On ne peut pas le modifier.
 */
public class GalacticBankClient {
    public void debitAccount(String accountId, double amount, int currencyCode) {
        System.out.println("[Banque Galactique] débit de " + amount + " (devise " + currencyCode + ") sur le compte " + accountId);
    }

    public void creditAccount(String accountId, double amount, int currencyCode) {
        System.out.println("[Banque Galactique] crédit de " + amount + " (devise " + currencyCode + ") sur le compte " + accountId);
    }
}
