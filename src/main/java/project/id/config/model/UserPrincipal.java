package project.id.config.model;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.transaction.annotation.Transactional;
import project.id.model.Users;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * @author pi
 */
public class UserPrincipal implements UserDetails {
    private static final long serialVersionUID = 1L;
    public static final String ROLE_PREFIX = "ROLE_";

    private final Users user;

    public UserPrincipal(Users user) {
        this.user = user;
    }

    @Transactional
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        final List<GrantedAuthority> authorities = new ArrayList<>();
        user.getRoles().forEach(role -> {
            authorities.add(new SimpleGrantedAuthority(ROLE_PREFIX + role.getName().toUpperCase()));
        });

        return authorities;
    }

    public Users getUser() {
        return this.user;
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        return user.getIsActive() && !user.getIsDeleted();
    }

    @Override
    public boolean isAccountNonLocked() {
        return user.getIsActive() && !user.getIsDeleted();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return user.getIsActive() && !user.getIsDeleted();
    }

    @Override
    public boolean isEnabled() {
        return user.getIsActive() && !user.getIsDeleted();
    }

}
