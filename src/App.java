public class App {
    public static void main(String[] args) throws Exception {

        DevWeb devWeb = new DevWeb();
        devWeb.comer();
        devWeb.desenvolverSite();

        DevAndroid devAndroid = new DevAndroid();
        devAndroid.comer();
        devAndroid.desenvolverApp();
        devAndroid.candidatarVagaPresidente();

        Jornalista jornalista = new Jornalista();
        jornalista.comer();
        jornalista.entrevistar();


    }
}
