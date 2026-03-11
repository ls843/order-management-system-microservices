package com.example.auth.web;

import com.example.auth.security.jwt.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
  private final AuthenticationManager authManager;
  private final JwtService jwtService;

  public AuthController(AuthenticationManager authManager, JwtService jwtService) {
    this.authManager = authManager; this.jwtService = jwtService;
  }

  public record LoginRequest(String username, String password) {}
  public record TokenResponse(String accessToken, String tokenType) {}

  @PostMapping("/login")
  public ResponseEntity<TokenResponse> login(@RequestBody LoginRequest req) {
    Authentication auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(req.username(), req.password()));
    List<String> roles = auth.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList();
    String token = jwtService.generate(auth.getName(), roles, 3600);
    return ResponseEntity.ok(new TokenResponse(token, "Bearer"));
  }
}
