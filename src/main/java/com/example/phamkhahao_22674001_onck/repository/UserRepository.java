    package com.example.phamkhahao_22674001_onck.repository;

    import org.springframework.data.jpa.repository.JpaRepository;
    import com.example.phamkhahao_22674001_onck.entity.User;

    import java.util.Optional;

    public interface UserRepository extends JpaRepository<User, Long> {

        Optional<User> findByUsername(String username);
    }


