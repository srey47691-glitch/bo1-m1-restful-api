package kh.edu.istad.bo1m1restfulapi.init;

import jakarta.annotation.PostConstruct;
import kh.edu.istad.bo1m1restfulapi.model.User;
import kh.edu.istad.bo1m1restfulapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitiallzation {

    private final UserRepository userRepository;

    @PostConstruct
    void init(){
        if (userRepository.count()==0){
            User user = new User();
            user.setFullName("Adminstrator");
            user.setUsername("admin");
            user.setPassword("qwer");
            user.setIsActive(true);


            User user2 = new User();
            user2.setFullName("Editor");
            user2.setUsername("editor");
            user2.setPassword("qwer");
            user2.setIsActive(true);


            User user3 = new User();
            user3.setFullName("long Baung");
            user3.setUsername("Baung");
            user3.setPassword("qwer");
            user3.setIsActive(true);
            userRepository.saveAll(List.of(user,user,user2,user3));

        }
    }

}
