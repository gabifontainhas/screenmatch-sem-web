package br.com.alura.screenmatch;

import br.com.alura.screenmatch.model.Serie;
import br.com.alura.screenmatch.service.ConsumoAPI;
import br.com.alura.screenmatch.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(ScreenmatchApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
		var consumoAPI = new ConsumoAPI();
        var chave = "cb1900e8";
        var busca = "Gilmore+Girls";
        var endereco = "https://www.omdbapi.com/?t=" + busca + "&apikey=" + chave;

        var json = consumoAPI.obterDados(endereco);
        System.out.println(json);

        ConverteDados conversor = new ConverteDados();
        Serie dados = conversor.obterDados(json, Serie.class);
        System.out.println(dados);
    }
}
