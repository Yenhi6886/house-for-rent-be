package com.example.be.repository;

import com.example.be.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);

    Optional<User> findByPhone(String phone);

    Optional<User> findByProviderIdAndProvider(String providerId, User.AuthProvider provider);

    boolean existsByUsername(String username);

    boolean existsByPhone(String phone);

    boolean existsByUsernameOrPhone(String username, String phone);

    Page<User> findAllByRoleIn(Collection<User.Role> roles, Pageable pageable);

    Page<User> findAllByRole(User.Role role, Pageable pageable);

    // Admin queries
    List<User> findByUsernameContaining(String username);

    List<User> findByPhoneContaining(String phone);

    List<User> findByRole(User.Role role);

    long countByRole(User.Role role);
}