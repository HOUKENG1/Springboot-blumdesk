package com.Sprintbootblumdesk.Sprintbootblumdesk_;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.Sprintbootblumdesk.Sprintbootblumdesk_")
@EnableJpaRepositories(basePackages = "com.Sprintbootblumdesk.Sprintbootblumdesk_")
@EntityScan(basePackages = "com.Sprintbootblumdesk.Sprintbootblumdesk_")
public class SprintbootblumdeskApplication {

    public static void main(String[] args) {
        SpringApplication.run(SprintbootblumdeskApplication.class, args);
    }

}

/*package com.Sprintbootblumdesk.Sprintbootblumdesk_;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {
    "com.Sprintbootblumdesk.Sprintbootblumdesk",
    "com.Sprintbootblumdesk.Sprintbootblumdesk_"
})
public class SprintbootblumdeskApplication {

    public static void main(String[] args) {
        SpringApplication.run(SprintbootblumdeskApplication.class, args);
    }

}*/

/*package com.Sprintbootblumdesk.Sprintbootblumdesk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.Sprintbootblumdesk.Sprintbootblumdesk_")
@EnableJpaRepositories(basePackages = "com.Sprintbootblumdesk.Sprintbootblumdesk_")
@EntityScan(basePackages = "com.Sprintbootblumdesk.Sprintbootblumdesk_")
public class SprintbootblumdeskApplication {

    public static void main(String[] args) {
        SpringApplication.run(SprintbootblumdeskApplication.class, args);
    }

}*/