package vn.iotstar.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

	// Định nghĩa user trong bộ nhớ
	@Bean
	public UserDetailsService userDetailsService(PasswordEncoder encoder) {
		// Admin có toàn quyền
		UserDetails admin = User.withUsername("chuong").password(encoder.encode("123")).roles("ADMIN") // quyền ADMIN
				.build();

		// User chỉ được xem 1 customer theo ID
		UserDetails user = User.withUsername("user").password(encoder.encode("123")).roles("USER") // quyền USER
				.build();

		return new InMemoryUserDetailsManager(admin, user);
	}

	// Mã hoá password
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	// Cấu hình phân quyền
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		return http.csrf(csrf -> csrf.disable())
				.authorizeHttpRequests(
						auth -> auth.requestMatchers("/hello").permitAll().requestMatchers("/customer/**")
								.authenticated().requestMatchers("/login", "/error").permitAll().anyRequest().denyAll())

				.formLogin(withDefaults()) // form login mặc định
				.build();
	}
}
