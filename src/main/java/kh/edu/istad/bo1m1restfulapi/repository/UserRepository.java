package kh.edu.istad.bo1m1restfulapi.repository;

import kh.edu.istad.bo1m1restfulapi.model.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;



public interface UserRepository extends JpaRepository<User, UUID> {

}
