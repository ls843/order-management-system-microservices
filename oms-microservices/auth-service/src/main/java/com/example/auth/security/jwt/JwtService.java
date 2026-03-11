package com.example.auth.security.jwt;

import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.*;
import java.time.Instant;
import java.util.*;
import java.text.ParseException;

public class JwtService {
  private final byte[] secret;
  public JwtService(String secret) { this.secret = secret.getBytes(); }

  public String generate(String username, List<String> roles, long ttlSeconds) {
    try {
      JWTClaimsSet claims = new JWTClaimsSet.Builder()
          .subject(username)
          .issueTime(new Date())
          .expirationTime(Date.from(Instant.now().plusSeconds(ttlSeconds)))
          .claim("roles", roles)
          .build();
      JWSHeader header = new JWSHeader(JWSAlgorithm.HS256);
      SignedJWT jwt = new SignedJWT(header, claims);
      jwt.sign(new MACSigner(secret));
      return jwt.serialize();
    } catch (Exception e) { throw new RuntimeException("Failed to sign JWT", e); }
  }

  public JWTClaimsSet validate(String token) {
    try {
      SignedJWT jwt = SignedJWT.parse(token);
      if (!jwt.verify(new MACVerifier(secret))) throw new RuntimeException("Invalid signature");
      Date exp = jwt.getJWTClaimsSet().getExpirationTime();
      if (exp != null && exp.before(new Date())) throw new RuntimeException("Token expired");
      return jwt.getJWTClaimsSet();
    } catch (ParseException | JOSEException e) { throw new RuntimeException("Invalid token", e); }
  }
}
