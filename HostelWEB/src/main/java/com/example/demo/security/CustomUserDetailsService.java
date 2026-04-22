package com.example.demo.security;

import com.example.demo.repository.AdminRepository;
import com.example.demo.repository.KorisnikRepository;
import model.Admin;
import model.Korisnik;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final AdminRepository adminRepository;
    private final KorisnikRepository korisnikRepository;

    public CustomUserDetailsService(AdminRepository adminRepository, KorisnikRepository korisnikRepository) {
        this.adminRepository = adminRepository;
        this.korisnikRepository = korisnikRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Optional<Admin> admin = adminRepository.findByEmail(email);
        if (admin.isPresent()) {
            return new User(
                admin.get().getEmail(),
                admin.get().getLozinka(),
                List.of(new SimpleGrantedAuthority("ROLE_ADMIN"))
            );
        }

        Optional<Korisnik> korisnik = korisnikRepository.findByEmail(email);
        if (korisnik.isPresent()) {
            return new User(
                korisnik.get().getEmail(),
                korisnik.get().getLozinka(),
                List.of(new SimpleGrantedAuthority("ROLE_USER"))
            );
        }

        throw new UsernameNotFoundException("Korisnik sa email-om '" + email + "' nije pronađen.");
    }
}
