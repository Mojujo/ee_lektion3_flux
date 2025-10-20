package se.mojujo.ee_lektion3_flux;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController("/cats")
public class CatController {

    private final CatWebClient catWebClient;

    @Autowired
    public CatController(CatWebClient catWebClient) {
        this.catWebClient = catWebClient;
    }

    @GetMapping
    private Mono<Cat> test() {
        return catWebClient.client
                .get()
                .retrieve()
                .bodyToMono(Cat.class);
    }

    @GetMapping("/fetchCat")
    public Mono<Cat> fetchCat() {
        return catWebClient.client
                .get()
                .retrieve()
                .bodyToMono(Cat.class)
                .map( catRequest -> {
                    System.out.println(catRequest);
                    return catRequest;
                });
    }
}
