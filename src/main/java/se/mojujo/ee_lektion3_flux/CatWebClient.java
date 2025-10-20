package se.mojujo.ee_lektion3_flux;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class CatWebClient {
    WebClient client = WebClient.create("https://cataas.com/cat?json=true");
}
