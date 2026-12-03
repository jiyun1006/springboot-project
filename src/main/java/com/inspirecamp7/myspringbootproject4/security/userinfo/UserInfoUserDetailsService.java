package com.inspirecamp7.myspringbootproject4.security.userinfo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserInfoUserDetailsService implements UserDetailsService {

    @Autowired
    private UserInfoRepository userInfoRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        Optional<UserInfo> optionalUserInfo = userInfoRepository.findByEmail(username);
//        Optional<UserInfoUserDetails> optionalUserInfoUserDetails =
//                optionalUserInfo.map(UserInfoUserDetails::new);
//        UserInfoUserDetails userDetails = optionalUserInfoUserDetails.orElseThrow(() ->
//                new UsernameNotFoundException("Security User Not Found" + username));

        return userInfoRepository.findByEmail(username)
                .map(UserInfoUserDetails::new)
                .orElseThrow(() -> new UsernameNotFoundException("Security User Not Found"));
    }

    public String addUser(UserInfo userInfo) {
        userInfo.setPassword(passwordEncoder.encode(userInfo.getPassword()));   // 평문 → BCrypt
        UserInfo savedUserInfo = userInfoRepository.save(userInfo);
        return savedUserInfo.getName() + " user added!!";
    }


}
