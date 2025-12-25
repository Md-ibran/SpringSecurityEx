package security_example_2.config;

import ch.qos.logback.core.CoreConstants;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import security_example_2.repository.UserRepository;
import security_example_2.service.JWTService;
import java.io.IOException;
import java.util.Collections;

@Component
public class JWTFilter extends OncePerRequestFilter {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private JWTService jwtService;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String JwtToken = request.getHeader("Authorization");
        if(JwtToken!=null && JwtToken.startsWith("Bearer ")){
            String Token = JwtToken.substring(7);
            String username = jwtService.validateTokenAndRetrieveSubject(Token);

            if(username != null && SecurityContextHolder.getContext().getAuthentication()==null) {
                var userDetails = userRepository.findByUsername(username);
                var authToken = new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        Collections.singleton(
                                new SimpleGrantedAuthority(userDetails.getRole())
                        )
                );


                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }



        }

        filterChain.doFilter(request,response);


    }
}
