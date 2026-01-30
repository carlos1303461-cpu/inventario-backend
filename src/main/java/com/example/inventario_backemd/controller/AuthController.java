package com.example.inventario_backemd.controller;

import com.example.inventario_backemd.dto.ApiResponse;
import com.example.inventario_backemd.dto.LoginRequest;
import com.example.inventario_backemd.dto.LoginResponse;
import com.example.inventario_backemd.security.JwtTokenProvider;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Autenticación", description = "Endpoints para autenticación con JWT")
@RestController
@RequestMapping("/api/auth")
public class AuthController {

  private final AuthenticationManager authenticationManager;
  private final JwtTokenProvider tokenProvider;

  public AuthController(AuthenticationManager authenticationManager,
      JwtTokenProvider tokenProvider) {
    this.authenticationManager = authenticationManager;
    this.tokenProvider = tokenProvider;
  }

  @Operation(summary = "Login", description = "Autentica un usuario y devuelve un token JWT", security = {} // 👈
                                                                                                            // Swagger:
                                                                                                            // este
                                                                                                            // endpoint
                                                                                                            // es
                                                                                                            // público
                                                                                                            // (sin
                                                                                                            // candado)
  )
  @PostMapping("/login")
  public ResponseEntity<ApiResponse<LoginResponse>> authenticateUser(
      @Valid @RequestBody LoginRequest loginRequest) {

    try {
      Authentication authentication = authenticationManager.authenticate(
          new UsernamePasswordAuthenticationToken(
              loginRequest.getUsername(),
              loginRequest.getPassword()));

      String token = tokenProvider.generateToken(authentication);

      LoginResponse loginResponse = new LoginResponse(token);

      ApiResponse<LoginResponse> response = ApiResponse.<LoginResponse>builder()
          .status(200)
          .message("Login exitoso")
          .data(loginResponse)
          .description("Autenticación completada correctamente")
          .build();

      return ResponseEntity.ok(response);

    } catch (BadCredentialsException ex) {
      // si tienes GlobalExceptionHandler, puedes delegar allí también
      throw new BadCredentialsException("Credenciales inválidas");
    }
  }
}
