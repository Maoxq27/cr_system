package com.system.config;

import com.system.entity.User;
import com.system.repository.UserRepository;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService {
    private final UserRepository userRepository;

    public UserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String account) throws UsernameNotFoundException {
        Optional<User> userOpt1 = userRepository.findById(account);
        Optional<User> userOpt2 = userRepository.findByEmail(account);

        User user;
        if (userOpt1.isPresent()){
            user = userOpt1.get();
        } else if (userOpt2.isPresent()) {
            user = userOpt2.get();
        }else {
            throw new UsernameNotFoundException("用户不存在");
        }

        if (user.getIsDeleted() !=0){
            throw new DisabledException("用户已被删除");
        }

        return new org.springframework.security.core.userdetails.User(
                user.getUserId(),
                user.getPassword(),
                AuthorityUtils.createAuthorityList("ROLE_"+user.getRole())
        );

    }
}
