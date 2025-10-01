package tj.abad.duobtms.congifuration;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.envers.repository.support.EnversRevisionRepositoryFactoryBean;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EntityScan("tj.abad.duobtms.*")
@ComponentScan(basePackages = { "tj.abad.duobtms.*" })
@EnableJpaRepositories(basePackages = { "tj.abad.duobtms.*" }, repositoryFactoryBeanClass = EnversRevisionRepositoryFactoryBean.class)
public class JPAConfiguration {
}
