package sorokin.school.springcore;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan("sorokin.school.springcore")
@PropertySource("classpath:application.properties")
public class AppConfiguration {
}
