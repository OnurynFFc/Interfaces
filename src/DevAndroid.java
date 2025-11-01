public class DevAndroid extends Pessoa implements Presidente {    
    void desenvolverApp() {
        System.out.println("Desenvolvendo app...");
    }

    @Override
    public void candidatarVagaPresidente(){
        System.out.println("Candidatando a vaga de presidente...");  
    }

    @Override
    void comer() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'comer'");
    }

    @Override
    void respirar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'respirar'");
    }

}
