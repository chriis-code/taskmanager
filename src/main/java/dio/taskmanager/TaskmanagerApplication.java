package dio.taskmanager;

import dio.taskmanager.domain.Task;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Optional;

@SpringBootApplication
public class TaskmanagerApplication {

    public static void main(String[] args) {

        SpringApplication.run(TaskmanagerApplication.class, args);

        Task task =  new Task("Ir para Academia", Optional.of("treinar pernas"));

    }

}
