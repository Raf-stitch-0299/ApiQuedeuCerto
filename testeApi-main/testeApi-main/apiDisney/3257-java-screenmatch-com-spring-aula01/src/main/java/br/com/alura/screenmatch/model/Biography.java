package br.com.alura.screenmatch.model;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)

public record Biography(
        @JsonProperty("full-name") String fullName,
        @JsonProperty("first-appearance") String firstAppearance,
        List<String> aliases,
        String publisher,
        String alignment

) {

}

//- - Define o nome oficial do campo no JSON que será usado tanto na serialização (objeto → JSON) quanto na desserialização (JSON → objeto).
//- Ou seja, você está dizendo: “Esse atributo Java corresponde exatamente a essa chave no JSON”.
//na API que usei era melhor ter usado o Property por que ele nao tem variavel


//- O campo "biography" no JSON não é só um texto, ele é um objeto com várias informações
//- Com Biography biography consigo acessar cada parte separadamente
