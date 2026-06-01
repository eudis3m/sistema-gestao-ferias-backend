package org.example.core.handler;

import org.example.core.jwt.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class HttpLogoutHandler implements LogoutSuccessHandler {


    private final JwtUtil jwtUtil;

    @Autowired
    public HttpLogoutHandler(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public void onLogoutSuccess(HttpServletRequest request, HttpServletResponse response,
                                Authentication authentication) throws IOException {
        // Remove token in redis.
        String token = this.jwtUtil.extractToken(request);
        /*if (token != null) {
            this.tokenService.deleteToken(token);
        }*/
        response.setStatus(HttpServletResponse.SC_OK);
        response.getWriter().flush();
    }
}
