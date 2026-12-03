package SENAI.Ipiranga.com.blogPessoal.Security;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;


@Configuration
@EnableWebSecurity
public class BasicSecurityConfig {

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	@Bean
	public AuthenticationManager authenticationManager(
			AuthenticationConfiguration configuration) throws Exception{
		return configuration.getAuthenticationManager();
	}
	
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
		CorsConfiguration configuration = new CorsConfiguration();
		configuration.setAllowedOrigins(
				List.of("http://locallHost:4200"));
		configuration.setAllowedMethods(
				List.of("GET","POST","PUT","DELETE","OPTIONS"));
		configuration.setAllowedHeaders(
				List.of("Authorization","Content-Type"));
		UrlBasedCorsConfigurationSource source = 
				new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**",configuration);
		return source;
	}
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http)
			throws Exception{
		http
			.cors(cors->{})
			.csrf(csrf -> csrf.disable())
			.sessionManagement(session ->
					session.sessionCreationPolicy(
							SessionCreationPolicy.STATELESS))
			.authorizeHttpRequests(auth -> auth
					.requestMatchers(HttpMethod.POST,
							"/usuario/logar",
							"/usuario/cadastrar").permitAll()
					.requestMatchers(HttpMethod.GET,
							"/tema",
							"/tema/{id}",
							"/tema/descricao/{descricao}"
					).permitAll()
					.requestMatchers(
							HttpMethod.GET,
							"/postagem",
							"/postagem/{id}",
							"/postagem/titulo//{titulo}"
					).permitAll()
					.anyRequest().authenticated()
			)
			.httpBasic(basic ->{});
		return http.build();
	}
}
