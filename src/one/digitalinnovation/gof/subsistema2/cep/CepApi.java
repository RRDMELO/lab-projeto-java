package one.digitalinnovation.gof.subsistema2.cep;

/**
 * Subsistema de CEP (API simulada).
 */
public class CepApi {

    private static CepApi instancia = new CepApi();

    private CepApi() {
        super();
    }

    public static CepApi getInstancia() {
        return instancia;
    }

    public String recuperarCidade(String cep) {
        // Simulação de consulta de CEP
        return "São Paulo";
    }

    public String recuperarEstado(String cep) {
        // Simulação de consulta de CEP
        return "SP";
    }
}
