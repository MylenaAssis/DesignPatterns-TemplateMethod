package br.com.lena.templateMethod;

public class PoliceOfficer extends Worker {
    @Override
    protected void work() {
        System.out.println("Trabalhando como policial");
    }
}
