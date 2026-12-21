package com.ecofinds;
import java.util.*;
import java.time.Instant;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import jakarta.servlet.http.HttpServletRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import org.springframework.stereotype.Component;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
@Component
class TokenService {
 private final byte[] secret; private final ObjectMapper json;
 TokenService(@Value("${eco.jwt.secret:}") String s,ObjectMapper json) {
   this.secret=(s.isBlank()? UUID.randomUUID().toString()+UUID.randomUUID():s).getBytes(StandardCharsets.UTF_8); this.json=json;
 }
 String enc(byte[] b){return Base64.getUrlEncoder().withoutPadding().encodeToString(b);}
 byte[] sign(String s) throws Exception {Mac mac=Mac.getInstance("HmacSHA256");mac.init(new SecretKeySpec(secret,"HmacSHA256"));return mac.doFinal(s.getBytes(StandardCharsets.UTF_8));}
 String issue(Long id) {try {String data=enc("{\"alg\":\"HS256\",\"typ\":\"JWT\"}".getBytes(StandardCharsets.UTF_8))+"."+enc(json.writeValueAsBytes(Map.of("sub",id,"exp",Instant.now().plusSeconds(43200).getEpochSecond())));return data+"."+enc(sign(data));}catch(Exception e){throw new IllegalStateException(e);}}
 Long require(HttpServletRequest request) {
  try {String h=request.getHeader("Authorization"); if(h==null||!h.startsWith("Bearer "))throw new Exception();
   String[] p=h.substring(7).split("\\."); if(p.length!=3||!MessageDigest.isEqual(sign(p[0]+"."+p[1]),Base64.getUrlDecoder().decode(p[2])))throw new Exception();
   var node=json.readTree(Base64.getUrlDecoder().decode(p[1]));if(node.get("exp").asLong()<=Instant.now().getEpochSecond())throw new Exception(); return node.get("sub").asLong();
  }catch(Exception e){throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Please sign in again.");}
 }
}
@Configuration
class Security {
 @Bean BCryptPasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 // Every private API endpoint verifies a signed, expiring bearer token and checks ownership.
 @Bean SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
  return http.csrf(c->c.disable()).sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS)).authorizeHttpRequests(a->a.anyRequest().permitAll()).build();
 }
}
