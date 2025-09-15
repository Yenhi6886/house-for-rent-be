package com.example.be.service;

import com.example.be.entity.User;
import com.example.be.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oauth2User = super.loadUser(userRequest);

        try {
            return processOAuth2User(userRequest, oauth2User);
        } catch (Exception ex) {
            throw new OAuth2AuthenticationException(ex.getMessage());
        }
    }

    private OAuth2User processOAuth2User(OAuth2UserRequest userRequest, OAuth2User oauth2User) {
        String providerId = oauth2User.getAttribute("sub");
        String email = oauth2User.getAttribute("email");
        String name = oauth2User.getAttribute("name");

        Optional<User> userOptional = userRepository.findByProviderIdAndProvider(
                providerId, User.AuthProvider.GOOGLE);

        User user;
        if (userOptional.isPresent()) {
            user = userOptional.get();
            updateExistingUser(user, oauth2User);
        } else {
            user = registerNewUser(providerId, oauth2User);
        }

        return new CustomOAuth2User(oauth2User, user);
    }

    private User registerNewUser(String providerId, OAuth2User oauth2User) {
        User user = new User();

        String email = oauth2User.getAttribute("email");
        String name = oauth2User.getAttribute("name");
        String picture = oauth2User.getAttribute("picture");

        // Tạo username từ email hoặc name
        String baseUsername = email != null ? email.split("@")[0]
                : name != null ? name.replaceAll("\\s+", "").toLowerCase() : "user" + System.currentTimeMillis();

        // Đảm bảo username là duy nhất
        String username = baseUsername;
        int counter = 1;
        while (userRepository.existsByUsername(username)) {
            username = baseUsername + counter;
            counter++;
        }

        user.setUsername(username);
        user.setPhone(""); // Phone sẽ được cập nhật sau
        user.setPassword(""); // Không cần password cho OAuth2
        user.setFullName(name);
        user.setAvatar(picture != null ? picture : "/images/default-avatar.png");
        user.setProvider(User.AuthProvider.GOOGLE);
        user.setProviderId(providerId);
        user.setRole(User.Role.USER);

        return userRepository.save(user);
    }

    private void updateExistingUser(User existingUser, OAuth2User oauth2User) {
        String name = oauth2User.getAttribute("name");
        String picture = oauth2User.getAttribute("picture");

        if (name != null && !name.equals(existingUser.getFullName())) {
            existingUser.setFullName(name);
        }

        if (picture != null && !picture.equals(existingUser.getAvatar())) {
            existingUser.setAvatar(picture);
        }

        userRepository.save(existingUser);
    }
}
