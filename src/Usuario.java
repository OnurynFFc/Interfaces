public class Usuario {
    void finalizarCompra( Endereco endereco) {
        System.out.println("antes: " + endereco.rua);
        endereco.rua = "Rua 02";
    }

    

}
