public class ControleTelevisao {

    private final int idControle;
    private String modelo;
    private int canalAtual;
    private boolean ligado;

    public ControleTelevisao(int idControle, String modelo) {
        this.idControle = idControle;
        this.modelo = modelo;
        this.ligado = false;
        this.canalAtual = 0; 
    }

    public boolean ligarDesligar() {
        ligado = !ligado;
        return ligado;
    }

    public int avancaCanal() {
        if (!ligado) return canalAtual;

        canalAtual++;

        if (canalAtual > 5) {
            canalAtual = 1;
        }

        return canalAtual;
    }

    public int retornaCanal() {
        if (!ligado) return canalAtual;

        canalAtual--;

        if (canalAtual < 1) {
            canalAtual = 5;
        }

        return canalAtual;
    }

    public boolean irParaCanal(int canal) {
        if (!ligado) return false;

        if (canal >= 1 && canal <= 5) {
            canalAtual = canal;
            return true;
        }

        return false;
    }

    public int getIdControle() {
        return idControle;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getCanalAtual() {
        return canalAtual;
    }

    public boolean isLigado() {
        return ligado;
    }
}


public class Main {
    public static void main(String[] args) {

        ControleTelevisao controle = new ControleTelevisao(1, "Samsung");

        System.out.println("ID: " + controle.getIdControle());
        System.out.println("Modelo: " + controle.getModelo());

       
        controle.ligarDesligar();
        System.out.println("Ligado: " + controle.isLigado());
        System.out.println("Canal atual: " + controle.getCanalAtual());


        for (int i = 0; i < 3; i++) {
            System.out.println("Canal: " + controle.avancaCanal());
        }


        if (controle.irParaCanal(7)) {
            System.out.println("Canal atual: " + controle.getCanalAtual());
        } else {
            System.out.println("Canal inexistente");
        }

      
        if (controle.irParaCanal(1)) {
            System.out.println("Canal atual: " + controle.getCanalAtual());
        } else {
            System.out.println("Canal inexistente");
        }

        
        for (int i = 0; i < 2; i++) {
            System.out.println("Canal: " + controle.retornaCanal());
        }

        
        controle.ligarDesligar();
        System.out.println("Ligado: " + controle.isLigado());
        System.out.println("Canal atual: " + controle.getCanalAtual());

      
        System.out.println("Canal após tentativa: " + controle.avancaCanal());
    }
}