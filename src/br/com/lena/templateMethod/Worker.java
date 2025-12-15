package br.com.lena.templateMethod;

public abstract class Worker {
    public void execRoutine() {
        initRoutine();
        getUp();
        goToWork();
        work();
        goBackHome();
    }

    private void goBackHome() {
    }

    protected abstract void work();

    private void initRoutine() {
        System.out.println("Iniciando rotina.");
    }

    private void getUp() {
        System.out.println("Levantando da cama");
    }

    protected void goToWork() {
        System.out.println("Ir ao trabalho.");
    }
}
