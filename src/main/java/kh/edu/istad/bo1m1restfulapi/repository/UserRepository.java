package kh.edu.istad.bo1m1restfulapi.repository;

import kh.edu.istad.bo1m1restfulapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Integer> {

}
