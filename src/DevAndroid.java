public class DevAndroid extends Pessoa implements Presidente {    
    void desenvolverApp() {
        System.out.println("Desenvolvendo app...");
    }

    @Override
    public void candidatarVagaPresidente(){
        System.out.println("Candidatando a vaga de presidente...");  
    }

}
