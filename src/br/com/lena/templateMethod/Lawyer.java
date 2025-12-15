package br.com.lena.templateMethod;

public class Lawyer extends Worker {
    @Override
    protected void work() {
        System.out.println("Trabalhando como advogado.");
    }

    @Override
    protected void goToWork() {
        System.out.println("Trabalhar de casa");
    }
}
