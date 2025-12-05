package com.techpixe.util;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.techpixe.entity.Admin;
import com.techpixe.entity.EventCreater;
import com.techpixe.repository.AdminRepository;
import com.techpixe.repository.EventCreatorRepository;


//@Service
//public class CustomUserDetailsService implements UserDetailsService 
//{
//
//    @Autowired
//    private EventCreatorRepository eventCreatorRepository;
//
//    @Override
//    public UserDetails loadUserByUsername(String identifier) throws UsernameNotFoundException 
//    {
//    	EventCreater eventCreater = eventCreatorRepository.findByMobileNumber(identifier)
//                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + identifier));
//
//        // Convert role to GrantedAuthority
//        List<GrantedAuthority> authorities = List.of(
//                new SimpleGrantedAuthority(eventCreater.getRole().name())
//        );
//
//        return new org.springframework.security.core.userdetails.User(
//        		identifier, // could be email or mobile
//        		eventCreater.getPassword(),
//                authorities
//        );
//    }
//
//}

@Service
public class CustomUserDetailsService implements UserDetailsService 
{

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private EventCreatorRepository eventCreatorRepository;

    @Override
    public UserDetails loadUserByUsername(String identifier) throws UsernameNotFoundException 
    {

        // 👉 First check ADMIN login (identifier = email)
        Optional<Admin> adminOpt = adminRepository.findByEmail(identifier);
        if (adminOpt.isPresent())
        {
            Admin admin = adminOpt.get();

            return new org.springframework.security.core.userdetails.User(
                    admin.getEmail(),
                    admin.getPassword(),
                    List.of(new SimpleGrantedAuthority(admin.getRole().name()))
            );
        }

        // 👉 Then check EVENT CREATOR (identifier = mobileNumber)
        Optional<EventCreater> ecOpt = eventCreatorRepository.findByMobileNumber(identifier);
        if (ecOpt.isPresent())
        {
            EventCreater ec = ecOpt.get();

            return new org.springframework.security.core.userdetails.User(
                    ec.getMobileNumber(),
                    ec.getPassword(), // for security, OTP login service will override this
                    List.of(new SimpleGrantedAuthority(ec.getRole().name()))
            );
        }

        throw new UsernameNotFoundException("User not found: " + identifier);
    }
}

