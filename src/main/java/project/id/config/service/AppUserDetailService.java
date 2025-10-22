package project.id.config.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.id.config.model.UserPrincipal;
import project.id.model.Users;
import project.id.repository.UsersRepository;

/**
 * @author pi
 */
@Service
@Transactional(readOnly = true)
public class AppUserDetailService implements UserDetailsService {
    @Autowired UsersRepository userRepository;

    public AppUserDetailService() {
        super();
    }

    @Override
    public UserDetails loadUserByUsername(final String username) throws UsernameNotFoundException {
        Users user = userRepository.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("Username " + username + " not found");
        }return new UserPrincipal(user);
  }
}
