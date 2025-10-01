package tj.abad.duobtms.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static tj.abad.duobtms.utils.DuobConstants.*;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
@RequiredArgsConstructor
public class WebSecurityConfig extends WebSecurityConfigurerAdapter {

    private final UserDetailsService userDetailsService;
    private final JwtRequestFilter authenticationFilter;
    private final RestAccessDeniedHandler accessDeniedHandler;
    private final JwtAuthenticationEntryPoint authenticationEntryPoint;

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.csrf().disable();
        http.authorizeRequests()
                .antMatchers("/v3/api-docs/**",
                        "/configuration/**",
                        "/swagger-ui*/**",
                        "/sync/**",
                        "/authenticate",
                        "/applications/image/load/**",
                        "/employees/image/**",
                        "/client/image/**",
                        "/employee-accounts/file/**",
                        "/customs-invoice/excel/download/**"
                ).permitAll()
                // Road section
                .mvcMatchers("/roads/**").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER)
                .mvcMatchers("/road-fuels/**").hasAnyAuthority(ROLE_ADMIN, ROLE_ENGINEER)
                .mvcMatchers("/truck/**").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER)
                .mvcMatchers("/drivers/**").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER)
                .mvcMatchers("/trailers/**").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER)
                .mvcMatchers("/truck-types/**").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER)
                .mvcMatchers("/fuels/**").hasAnyAuthority(ROLE_ADMIN, ROLE_ENGINEER)
                // Cash
                .mvcMatchers("/articles/**").hasAnyAuthority(ROLE_ADMIN, ROLE_CASHIER, ROLE_MANAGER)
                .mvcMatchers("/exchanges/**").hasAnyAuthority(ROLE_ADMIN, ROLE_CASHIER, ROLE_MANAGER)
                .mvcMatchers(HttpMethod.GET, "/applications/**").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER, ROLE_CASHIER, ROLE_WAREHOUSEMAN, ROLE_ENGINEER)
                .mvcMatchers(HttpMethod.PUT, "/applications/*/admin-approval").hasAnyAuthority(ROLE_ADMIN)
                .mvcMatchers("/applications/**").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER)
                .mvcMatchers("/money-transactions/cargo-issue/*").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER)
                .mvcMatchers("/money-transactions/**").hasAnyAuthority(ROLE_ADMIN, ROLE_CASHIER)
                .mvcMatchers("/employee-accounts/cashier-confirmation/*").hasAnyAuthority(ROLE_ADMIN, ROLE_CASHIER)
                .mvcMatchers("/employee-accounts/admin-confirmation/*").hasAnyAuthority(ROLE_ADMIN)
                .mvcMatchers("/employee-accounts/*/file").hasAnyAuthority(ROLE_ADMIN, ROLE_CASHIER)
                .mvcMatchers("/employee-accounts/**").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER, ROLE_CASHIER)
                // Cargo
                .mvcMatchers("/products/**").hasAuthority(ROLE_ADMIN)
                .mvcMatchers("/cargos-types/all").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER, ROLE_WAREHOUSEMAN, ROLE_ENGINEER)
                .mvcMatchers("/cargos-types/**").hasAuthority(ROLE_ADMIN)
                .mvcMatchers("/tariffs/**").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER)
                .mvcMatchers("/customs-codes/**").hasAuthority(ROLE_ADMIN)
                .mvcMatchers("/customs-invoice/**").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER)
                // Sync
                .mvcMatchers("/sync/**").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER, ROLE_CASHIER, ROLE_ENGINEER, ROLE_WAREHOUSEMAN)
                // Setting
                .mvcMatchers("/warehouses/balances").hasAnyAuthority(ROLE_MANAGER, ROLE_CASHIER)
                .mvcMatchers("/warehouses/secondary-money-unit").hasAnyAuthority(ROLE_MANAGER, ROLE_CASHIER,ROLE_ADMIN)
                .mvcMatchers("/warehouses/**").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER)
                .mvcMatchers("/providers/**").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER)
                .mvcMatchers("/employees/all").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER, ROLE_CASHIER, ROLE_ENGINEER, ROLE_WAREHOUSEMAN)
                .mvcMatchers("/employees/profile").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER, ROLE_CASHIER, ROLE_ENGINEER, ROLE_WAREHOUSEMAN)
                .mvcMatchers("/employees/avatar").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER, ROLE_CASHIER, ROLE_ENGINEER, ROLE_WAREHOUSEMAN)
                .mvcMatchers("/employees/avatar/*").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER, ROLE_CASHIER, ROLE_ENGINEER, ROLE_WAREHOUSEMAN)
                .mvcMatchers("/employees/change-password").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER, ROLE_CASHIER, ROLE_ENGINEER, ROLE_WAREHOUSEMAN)
                .mvcMatchers("/employees/**").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER, ROLE_CASHIER, ROLE_ENGINEER, ROLE_WAREHOUSEMAN)
                .mvcMatchers("/clients/profile").hasAnyAuthority(ROLE_ADMIN, ROLE_CLIENT)
                .mvcMatchers("/clients/avatar").hasAnyAuthority(ROLE_ADMIN, ROLE_CLIENT)
                .mvcMatchers("/clients/avatar/*").hasAnyAuthority(ROLE_ADMIN, ROLE_CLIENT)
                .mvcMatchers("/clients/change-password").hasAnyAuthority(ROLE_ADMIN, ROLE_CLIENT)
                .mvcMatchers("/clients/balance").hasAnyAuthority(ROLE_ADMIN, ROLE_CLIENT)
                .mvcMatchers("/clients/income-cargos").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER,ROLE_CLIENT)
                .mvcMatchers("/clients/income-cargos/*").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER,ROLE_CLIENT)
                .mvcMatchers("/clients/reconciliation").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER,ROLE_CLIENT)
                .mvcMatchers("/clients/reconciliation/*").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER,ROLE_CLIENT)
                .mvcMatchers(HttpMethod.GET, "/clients/**").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER, ROLE_WAREHOUSEMAN,ROLE_CLIENT, ROLE_CASHIER)
                .mvcMatchers("/clients/**").hasAnyAuthority(ROLE_ADMIN, ROLE_MANAGER, ROLE_CASHIER)
                .anyRequest().authenticated()
//                .anyRequest().permitAll()
                .and()
                .exceptionHandling().accessDeniedHandler(accessDeniedHandler)
                .authenticationEntryPoint(authenticationEntryPoint)
                .and()
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and().addFilterBefore(authenticationFilter, UsernamePasswordAuthenticationFilter.class);
    }

    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder());
    }

    @Bean
    @Override
    public AuthenticationManager authenticationManagerBean() throws Exception {
        return super.authenticationManagerBean();
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
