package br.com.lena.templateMethod;

public class Fireman extends Worker {

    @Override
    protected void work() {
        System.out.println("Trabalhando como bombeiro");
    }
}
