package fr.eni.nasa.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
public class SecurityConfiguration {

    // configuration de l'utilisation de la base de donnée pour se connecter
    // Rien à changer ici (même tables : utilisateur / roles)
    @Bean
    UserDetailsManager userDetailsManager(DataSource dataSource) {
        JdbcUserDetailsManager jdbc = new JdbcUserDetailsManager(dataSource);

        // requête pour l'utilisateur
        jdbc.setUsersByUsernameQuery("select pseudo, password, actif from profil where pseudo = ?");

        // requête pour le rôle
        jdbc.setAuthoritiesByUsernameQuery("select pseudo, role from roles where pseudo = ?");

        return jdbc;
    }

    // gestion des droits
    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http.authorizeHttpRequests(auth -> {

            // pages publiques
            auth
                    .requestMatchers("/", "/login", "/register", "/error").permitAll()
                    .requestMatchers("/css/*").permitAll()
                    .requestMatchers("/image/*").permitAll()

                    // pages Astronauts : il faut être connecté
                    .requestMatchers("/astronauts/**").authenticated()

                    // page profil : il faut être connecté
                    .requestMatchers("/profile").authenticated()

                    // page logout (affichage + action)
                    .requestMatchers("/logout").permitAll()

                    // page logout (affichage + action)
                    .requestMatchers("/error").permitAll()

                    // tout le reste est refusé
                    .anyRequest().denyAll();
        });

        // login
        http.formLogin(form -> {
            form.loginPage("/login").permitAll();
            form.defaultSuccessUrl("/");
        });

        // logout
        http.logout(logout -> {
            logout.invalidateHttpSession(true)
                    .clearAuthentication(true)
                    .deleteCookies("JSESSIONID")
                    .logoutUrl("/logout")
                    .logoutSuccessUrl("/")
                    .permitAll();
        });

        return http.build();
    }
}
