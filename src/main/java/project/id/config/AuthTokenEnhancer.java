package project.id.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.common.DefaultOAuth2AccessToken;
import org.springframework.security.oauth2.common.OAuth2AccessToken;
import org.springframework.security.oauth2.provider.OAuth2Authentication;
import org.springframework.security.oauth2.provider.token.TokenEnhancer;
import org.springframework.transaction.annotation.Transactional;
import project.id.config.model.UserPrincipal;
import project.id.model.Roles;
import project.id.model.Users;
import project.id.repository.UsersRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author pi
 */
public class AuthTokenEnhancer implements TokenEnhancer {
    @Autowired UsersRepository userRepository;

    @Override
    @Transactional
    public OAuth2AccessToken enhance(OAuth2AccessToken accessToken, OAuth2Authentication authentication) {
        var comingSession = authentication.getPrincipal();
        if (comingSession.toString().equals("new-client")) {
            Users user = userRepository.findByUsername("admin");
            ((DefaultOAuth2AccessToken) accessToken).setAdditionalInformation(getUserInfo(user));
            return accessToken;
        }

        UserPrincipal principal = (UserPrincipal) authentication.getPrincipal();
        Users user = principal.getUser();
        ((DefaultOAuth2AccessToken) accessToken).setAdditionalInformation(getUserInfo((user)));
        return accessToken;
    }

    private Map<String, Object> getUserInfo(Users user) {
        Map<String, Object> additionalInfo = new HashMap<>();
        additionalInfo.put("user_id", user.getId());
        additionalInfo.put("roles", user.getRoles().stream()
                .map(Roles::getName).collect(Collectors.toList()));
        additionalInfo.put("roleId", user.getRoles().stream()
                .map(Roles::getId).collect(Collectors.toList()));
        additionalInfo.put("username", user.getUsername());
        return additionalInfo;
    }
}
