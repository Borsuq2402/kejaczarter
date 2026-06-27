package pl.kejaczarter.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import pl.kejaczarter.model.Yacht;
import pl.kejaczarter.repository.YachtRepository;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(YachtRepository yachtRepository) {
        return args -> {
            yachtRepository.save(new Yacht(
                    "Keja One",
                    "Nexus Revo 870",
                    6,
                    650,
                    ""
            ));

            yachtRepository.save(new Yacht(
                    "Keja Two",
                    "Antila 27",
                    8,
                    750,
                    ""
            ));

            yachtRepository.save(new Yacht(
                    "Keja Three",
                    "Maxus 28",
                    8,
                    850,
                    ""
            ));
        };
    }
}
