import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;


public class PokemonApi {
    // URL da API para buscar os dados sobre os Pokémons
    //private static final String URL = "https://pokeapi.co/api/v2/pokemon/";
    private static final String URL = "https://pokeapi.co/api/v2/";

    // Criar o Cliente para comunicação HTTP
    private final HttpClient client;

    public PokemonApi() {
        this.client = HttpClient.newHttpClient();
    }

    // Requisição GET
    public String get(String endpoit) throws Exception {
        //Requisição para busca de um Pokémon
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL + endpoit))
                .GET()
                .build();

        //Configuração de resposta
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if(response.statusCode() != 200) {
            throw new RuntimeException("Erro na requisição HTTP");
        }

        return response.body();
    }

    public String buscarPokemon(String nome) throws Exception {
        return get("pokemon/" + nome);
    }

    public String buscarEvolucao(int id) throws Exception {
        return get("evolution-chain/" + id);
    }

}
