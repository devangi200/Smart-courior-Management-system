package com.example.Smart.Courier.Management.System.Repository;

import com.example.Smart.Courier.Management.System.Enum.Role;
import com.example.Smart.Courier.Management.System.Model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<Users,Integer> {
    Optional<Users> findByUserName(String userName);
    Optional<Users> findById(int userId);
    List<Users> findByRole(Role role);

}
