package com.mywork.v1;
 import org.springframework.beans.factory.annotation.Autowired;
 import org.springframework.http.ResponseEntity;
 import org.springframework.security.core.annotation.AuthenticationPrincipal;
 import org.springframework.security.oauth2.core.oidc.user.OidcUser;
 import org.springframework.web.bind.annotation.GetMapping;
 import org.springframework.web.bind.annotation.RestController;

 import com.fasterxml.jackson.core.JsonProcessingException;
 import com.fasterxml.jackson.databind.ObjectMapper;

 @RestController
 public class ClaimsDebugController {
     private final ObjectMapper mapper;

     @Autowired
     public ClaimsDebugController(ObjectMapper mapper) {
         this.mapper = mapper;
     }
        @GetMapping(value = "/claims", produces = "application/json")
        public ResponseEntity<String> get(@AuthenticationPrincipal OidcUser oidcUser) {
            if (oidcUser == null) {
                return ResponseEntity.status(401).body("Non authentifié");
            }
            try {
                return ResponseEntity.ok(
                    mapper.writerWithDefaultPrettyPrinter()
                        .writeValueAsString(oidcUser.getClaims())
                );
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
        }



 }
