package OIBSIP_domain_taskno2.ATM;

import OIBSIP_domain_taskno2.ATM.Bank;

public class ATMApp {
    public static void main(String[] args) {
        Bank bank = new Bank();
        ATM atm = new ATM(bank);

        boolean loginSuccess = false;
        while (!loginSuccess) {
            loginSuccess = atm.login();
        }
        atm.operate();
    }
}
