package project.id.config;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.id.config.model.UserPrincipal;
import project.id.model.AuditEntity;
import project.id.model.Roles;

/**
 * @author pi
 */
@Service
public class Session {

    public String user(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        return userDetails.getUsername();
    }

    public String userId(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication.getPrincipal() instanceof UserPrincipal) {
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            return userPrincipal.getUser().getId();
        }
        return null;
    }

    public String role() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .findFirst()
                .orElse(null);
    }

    @Transactional
    public String getRoleId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication.getPrincipal() instanceof UserPrincipal) {
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            return userPrincipal.getUser().getRoles()
                    .stream()
                    .map(Roles::getId)
                    .findFirst()
                    .orElse(null);
        }
        return null;
    }

    @Transactional
    public String getRoleName() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication.getPrincipal() instanceof UserPrincipal) {
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            return userPrincipal.getUser().getRoles()
                    .stream()
                    .map(Roles::getName)
                    .findFirst()
                    .orElse(null);
        }
        return null;
    }

    public <T extends AuditEntity> void setCreatedBy(T entity) {
        String username = user();
        entity.setCreatedBy(username);
        entity.setUpdatedBy(username);
    }

    public <T extends AuditEntity> void setUpdatedBy(T entity) {
        String username = user();
        entity.setUpdatedBy(username);
    }
}
