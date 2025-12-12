package com.ecommerce.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ecommerce.api.model.Usuario;
import com.ecommerce.api.service.UsuarioService;
import java.util.*;
import java.util.regex.Pattern;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    // REGISTRO
    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody Usuario usuario) {
        Map<String, Object> respuesta = new HashMap<>();

        // Validar formato del email
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        if (usuario.getEmail() == null || !Pattern.matches(emailRegex, usuario.getEmail())) {
            respuesta.put("mensaje", "Formato de correo electrónico inválido");
            respuesta.put("estado", false);
            return respuesta;
        }

        // Validar longitud mínima de la contraseña
        if (usuario.getPassword() == null || usuario.getPassword().length() < 6) {
            respuesta.put("mensaje", "La contraseña debe tener al menos 6 caracteres");
            respuesta.put("estado", false);
            return respuesta;
        }

        // Verificar correo duplicado
        if (usuarioService.obtenerPorEmail(usuario.getEmail()).isPresent()) {
            respuesta.put("mensaje", "El correo ya está registrado");
            respuesta.put("estado", false);
            return respuesta;
        }

        usuarioService.registrarUsuario(usuario);
        respuesta.put("mensaje", "Usuario registrado exitosamente");
        respuesta.put("estado", true);
        return respuesta;
    }

    // LOGIN
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> datos) {
        Map<String, Object> respuesta = new HashMap<>();

        String email = datos.get("email");
        String password = datos.get("password");

        if (usuarioService.validarLogin(email, password)) {
            respuesta.put("mensaje", "Login exitoso");
            respuesta.put("estado", true);
        } else {
            respuesta.put("mensaje", "Credenciales incorrectas");
            respuesta.put("estado", false);
        }

        return respuesta;
    }

    // LISTAR USUARIOS (para pruebas)
    @GetMapping("/users")
    public List<Usuario> listar() {
        return usuarioService.listarUsuarios();
    }

    // OBTENER DATOS DEL USUARIO POR EMAIL
    @GetMapping("/user/{email}")
    public Map<String, Object> obtenerUsuario(@PathVariable String email) {
        return usuarioService.obtenerPorEmail(email)
            .map(usuario -> {
                Map<String, Object> data = new HashMap<>();
                data.put("name", usuario.getName());
                data.put("lastname", usuario.getLastname());
                data.put("email", usuario.getEmail());
                data.put("phone", usuario.getPhone());
                return data;
            })
            .orElse(null);
    }

}
