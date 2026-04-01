import br.com.produtos.Titulo;
import br.com.utils.Dados;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.*;

import java.util.ArrayList;
import java.util.List;

public class PrincipalComBusca {
    static void main() throws IOException, InterruptedException {
        List<Titulo> titulos = new ArrayList<>();
        Gson gson = new GsonBuilder()
                .setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE)
                .setPrettyPrinting()
                .create();

        Dados dados = new Dados();

        //verifica e adiciona os filmes na lista de filmes do usuario
        dados.entradaDados(titulos);

        System.out.println(titulos);

        dados.converterListaFilmesJson(titulos);
    }
}

