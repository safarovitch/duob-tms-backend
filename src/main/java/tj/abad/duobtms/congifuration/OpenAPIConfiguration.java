package tj.abad.duobtms.congifuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenAPIConfiguration {

    @Bean
    public OpenAPI customOpenApi() {
        return new OpenAPI().info(
                new Info().title("Duob TMS API")
                        .version("1.0").description("Application for logistic")
                        .license(
                                new License().name("Apache 2.0")
                                        .url("http://www.apache.org/licenses/LICENSE-2.0.html")
                        ).contact(
                        new Contact().name("Mizrobov Dilshod").email("dilshod.mizrobov1994@gmail.com")
                )
        ).servers(
                List.of(new Server().url("http://localhost:8080/duobtms").description("Dev service"),
                        new Server().url("http://localhost:8080/duobtms").description("Beta service"))
        );
    }
}
