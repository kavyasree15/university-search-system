package com.university.auth.security;

import com.university.auth.service.JwtService;
import io.grpc.*;
import net.devh.boot.grpc.server.interceptor.GrpcGlobalServerInterceptor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

@GrpcGlobalServerInterceptor
public class JwtServerInterceptor implements ServerInterceptor {

    private static final Metadata.Key<String> AUTHORIZATION_KEY = 
            Metadata.Key.of("Authorization", Metadata.ASCII_STRING_MARSHALLER);

    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    public JwtServerInterceptor(JwtService jwtService, UserDetailsService userDetailsService) {
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    @Override
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
            ServerCall<ReqT, RespT> call, Metadata headers, ServerCallHandler<ReqT, RespT> next) {
        
        String fullToken = headers.get(AUTHORIZATION_KEY);
        
        // Skip security for public methods (Login, Register, Reflection, Health)
        String methodName = call.getMethodDescriptor().getFullMethodName().toLowerCase();
        if (methodName.contains("login") || 
            methodName.contains("register") || 
            methodName.contains("reflection") ||
            methodName.contains("health")) {
            return next.startCall(call, headers);
        }

        if (fullToken == null || !fullToken.startsWith("Bearer ")) {
            call.close(Status.UNAUTHENTICATED.withDescription("Authorization token is missing"), new Metadata());
            return new ServerCall.Listener<ReqT>() {};
        }

        String token = fullToken.substring(7);
        try {
            if (jwtService.validateToken(token)) {
                String username = jwtService.getUsernameFromToken(token);
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                UsernamePasswordAuthenticationToken authentication = 
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(authentication);
                return next.startCall(call, headers);
            } else {
                call.close(Status.UNAUTHENTICATED.withDescription("Token validation failed in JwtService"), new Metadata());
                return new ServerCall.Listener<ReqT>() {};
            }
        } catch (Exception e) {
            call.close(Status.UNAUTHENTICATED.withDescription("Auth Error: " + e.getMessage()), new Metadata());
            return new ServerCall.Listener<ReqT>() {};
        }
    }
}
