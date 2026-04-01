package br.com.utils;

import br.com.excecao.ErroDeConversaoAnoException;
import br.com.modelos.TituloOmdb;
import br.com.produtos.Titulo;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Dados {
    Scanner leitura = new Scanner(System.in);
    String busca = "";
    Gson gson = new GsonBuilder()
            .setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE)
            .setPrettyPrinting()
            .create();

    public void entradaDados(List<Titulo> listaTitulos){
        while (true) {
            System.out.println("\n-> Digite um filme pra busca ou 'sair': ");
            busca = leitura.nextLine();

            if(busca.trim().toLowerCase().startsWith("sair")){
                break;
            }

            String endereco = "https://www.omdbapi.com/?t=" + busca.replace(" ", "+") + "&apikey=6dc6be91";
            try {
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(endereco))
                        .build();
                HttpResponse<String> response = client
                        .send(request, HttpResponse.BodyHandlers.ofString());

                String json = response.body();
                //System.out.println(json);

                TituloOmdb meuTituloOmdb = gson.fromJson(json, TituloOmdb.class);
                //System.out.println(meuTituloOmdb);

                Titulo meuTitulo = new Titulo(meuTituloOmdb);

                System.out.println("***Titulo convertido***");
                System.out.println(meuTitulo);

                listaTitulos.add(meuTitulo);
            } catch (NumberFormatException | IOException | InterruptedException e) {
                System.out.println("Aconteceu um erro: ");
                System.out.println(e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Algum erro de argumento na busca, verifique o endereço");
            } catch (ErroDeConversaoAnoException e) {
                System.out.println(e.getMessage());
            } catch (Exception e){
                System.out.println("Erro inesperado: " + e);
            }

        }
    }

    public void converterListaFilmesJson(List<Titulo> listaTitulos) throws IOException {
        FileWriter escrita = new FileWriter("filmes.json");
        escrita.write(gson.toJson(listaTitulos));
        escrita.close();
    }
}
