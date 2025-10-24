package br.com.alura.screenmatch.principal;

import br.com.alura.screenmatch.model.ResultadoBusca;
import br.com.alura.screenmatch.service.ConsumoApi;
import br.com.alura.screenmatch.service.ConverteDados;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Principal {
    private Scanner teclado = new Scanner(System.in);

    private final ConsumoApi consumoApi = new ConsumoApi();
    private final ConverteDados converteDados = new ConverteDados();

    private final String ENDERECO ="https://www.superheroapi.com/api.php/cd27399774f2363b03294d496476c8ac/search/";

    public void exibirMenu(){
        System.out.println("Digite nome do heroi ");
        var nomeHeroi = teclado.nextLine().trim();
        //.trim()   remover espaços em branco no início e no fim de uma string.
        var nomeHeroiEncoded = nomeHeroi.replace(" ", "+");


        // ✅ usa o nome codificado
        var json = consumoApi.obterDados(ENDERECO + nomeHeroiEncoded);

        System.out.println("Resposta da API: " + json);

        var resultado = converteDados.obterDados(json, ResultadoBusca.class);

        if ("success".equalsIgnoreCase(resultado.response())) {
            resultado.results().forEach(p -> {
                System.out.println("ID: " + p.id());
                System.out.println("Nome: " + p.name());

                System.out.println("Poderes:");
                System.out.println("  Inteligência: " + p.powerstats().intelligence());
                System.out.println("  Força: " + p.powerstats().strength());
                System.out.println("  Velocidade: " + p.powerstats().speed());
                System.out.println("  Durabilidade: " + p.powerstats().durability());
                System.out.println("  Poder: " + p.powerstats().power());
                System.out.println("  Combate: " + p.powerstats().combat());

                System.out.println("Biografia:");
                System.out.println("  Nome completo: " + p.biography().fullName());
                System.out.println("  Primeira aparição: " + p.biography().firstAppearance());
                System.out.println("  Aliases: " + String.join(", ", p.biography().aliases()));

                System.out.println("Aparência:");
                System.out.println("  Gênero: " + p.appearance().gender());
                System.out.println("  Raça: " + p.appearance().race());
                System.out.println("  Altura: " + String.join(" / ", p.appearance().height()));
                System.out.println("  Peso: " + String.join(" / ", p.appearance().weight()));
                System.out.println("  Olhos: " + p.appearance().eyeColor());
                System.out.println("  Cabelo: " + p.appearance().hairColor());

                System.out.println("Conexões:");
                System.out.println("  Afiliações: " + p.connections().groupAffiliation());
                System.out.println("  Familiares: " + p.connections().relatives());

                System.out.println("-----------------------------");
            });
        } else {
            System.out.println("Erro na busca: " + json);
        }

        }
    }
