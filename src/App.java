public class App {
    public static void main(String[] args) throws Exception {

        Endereco endereco = new Endereco();
        endereco.rua = "Rua 01";
        
         // passagem por valor
        Usuario usuario = new Usuario();
        usuario.finalizarCompra(endereco);
        endereco.rua ="Rua 03";
        System.out.println("depois: " + endereco.rua);





        // DevWeb devWeb = new DevWeb();
        // devWeb.comer();
        // devWeb.desenvolverSite();

        // DevAndroid devAndroid = new DevAndroid();
        // devAndroid.comer();
        // devAndroid.desenvolverApp();
        // devAndroid.candidatarVagaPresidente();

        // Jornalista jornalista = new Jornalista();
        // jornalista.comer();
        // jornalista.entrevistar();


    }
}
