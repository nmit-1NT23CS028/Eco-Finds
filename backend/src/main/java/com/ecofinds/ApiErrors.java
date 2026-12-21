package com.ecofinds;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.*;
import java.util.Map;
@RestControllerAdvice
class ApiErrors{
 @ExceptionHandler(ResponseStatusException.class) ResponseEntity<Map<String,String>> handle(ResponseStatusException e){return ResponseEntity.status(e.getStatusCode()).body(Map.of("message",e.getReason()==null?"Request failed":e.getReason()));}
 @ExceptionHandler(org.springframework.dao.DataIntegrityViolationException.class) ResponseEntity<Map<String,String>> conflict(){return ResponseEntity.status(409).body(Map.of("message","Conflicting change. Refresh and try again."));}
}
